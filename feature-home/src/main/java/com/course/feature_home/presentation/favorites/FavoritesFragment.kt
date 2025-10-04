package com.course.feature_home.presentation.favorites

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.doOnLayout
import androidx.core.view.isVisible
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.course.feature_home.R
import com.course.feature_home.databinding.FragmentFavoritesBinding
import com.course.feature_home.presentation.home.CourseAdapter
import com.course.feature_home.presentation.home.CourseViewModel
import com.google.android.material.bottomnavigation.BottomNavigationView
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class FavoritesFragment : Fragment() {
    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private val viewModel by activityViewModel<CourseViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        setupRecycler()
        applyBottomInsetForNav()
        return binding.root
    }

    private fun setupRecycler() {
        binding.rvCourses.layoutManager = LinearLayoutManager(requireContext())

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.favoriteCourses.collect { favorites ->
                    binding.rvCourses.adapter = CourseAdapter(favorites, viewModel::saveCourse)
                    binding.rvCourses.isVisible = favorites.isNotEmpty()
                }
            }
        }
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
