package com.course.feature_home.presentation.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.ViewCompat
import androidx.core.view.doOnLayout
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.course.feature_home.databinding.FragmentHomeBinding
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.course.feature_home.R
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!


    private val viewModel by activityViewModel<CourseViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        applyBottomInsetForNav()
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecycler()

        binding.tvSort.setOnClickListener{
            viewModel.sortByPubDate()
        }
    }

    private fun setupRecycler() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.courses.collect {
                    when (it) {
                        is HomeUiState.Success -> {
                            binding.progress.isVisible = false
                            binding.rvCourses.isVisible = true
                            binding.rvCourses.layoutManager = LinearLayoutManager(requireContext())
                            binding.rvCourses.adapter = CourseAdapter(it.courses, viewModel::saveCourse)
                        }


                        is HomeUiState.Error -> {
                            binding.progress.isVisible = false
                            binding.rvCourses.isVisible = false
                            Toast.makeText(requireContext(), it.message, Toast.LENGTH_SHORT).show()
                        }
                        HomeUiState.Loading -> {
                            binding.progress.isVisible = true
                            binding.rvCourses.isVisible = false
                        }

                        HomeUiState.Empty -> Unit
                    }
                }
            }
        }

        /*val demo = listOf(
            Course(
                title = "Java-разработчик с нуля",
                description = "Освойте backend-разработку и программирование на Java, фреймворки…",
                price = "999 ₽",
                hasLike = true,
                rate = "4.9",
                startDate = "12.09.2023",
                publishDate = "12.09.2023"
            ),
            Course(
                title = "3D-дженералист",
                description = "Стань универсальным специалистом, который умеет...",
                price = "12 000 ₽",
                hasLike = true,
                rate = "4.9",
                startDate = "12.09.2023",
                publishDate = "12.09.2023"
            ),
            Course(
                title = "Android-разработка",
                description = "Практический курс по созданию приложений на Kotlin",
                price = "Бесплатно",
                hasLike = true,
                rate = "4.9",
                startDate = "12.09.2023",
                publishDate = "12.09.2023"
            )
        )*/



    }

    private fun applyBottomInsetForNav() {
        val rv = binding.rvCourses

        ViewCompat.setOnApplyWindowInsetsListener(rv) { v, insets ->
            val systemBottom = insets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom
            if (systemBottom > 0) {
                v.updatePadding(bottom = rv.paddingBottom + systemBottom)
            }
            insets
        }


        val mainFragment = parentFragment?.parentFragment
        val bottomNav = mainFragment?.view?.findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav?.doOnLayout {
            rv.updatePadding(bottom = rv.paddingBottom + bottomNav.height)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
