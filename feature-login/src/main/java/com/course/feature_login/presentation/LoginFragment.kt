package com.course.feature_login.presentation

import android.content.Intent
import android.os.Bundle
import android.text.SpannableStringBuilder
import android.text.style.ForegroundColorSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.net.toUri
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.course.feature_login.R
import com.course.feature_login.databinding.FragmentLoginBinding
import org.koin.androidx.viewmodel.ext.android.viewModel


class LoginFragment : Fragment() {

    private lateinit var binding: FragmentLoginBinding

    private val viewModel: LoginViewModel by viewModel()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val text = SpannableStringBuilder()
            .append(getString(R.string.no_account), ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(requireContext(), R.color.text_color)), 0)
            .append(" ")
            .append(getString(R.string.registration), ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(requireContext(), R.color.button_bg)), 0)

        binding.registrationText.text = text

        binding.emailEditText.setText(viewModel.email.value)
        binding.passwordEditText.setText(viewModel.password.value)

        binding.vkButton.setOnClickListener {
            openUrl(getString(R.string.vk_page))
        }

        binding.okButton.setOnClickListener {
            openUrl(getString(R.string.ok_page))
        }

        binding.emailEditText.doOnTextChanged { text, _, _, _ ->
            viewModel.setEmail(text.toString())
        }
        binding.passwordEditText.doOnTextChanged { text, _, _, _ ->
            viewModel.setPassword(text.toString())
        }


        binding.loginButton.setOnClickListener {
            if (viewModel.canLogin()) {
                findNavController().navigate(LoginFragmentDirections.actionLoginFragmentToMainFragment())
            } else {
                Toast.makeText(requireContext(), getString(R.string.login_error), Toast.LENGTH_SHORT).show()
            }
        }
    }


    private fun openUrl(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, url.toUri())
        startActivity(intent)
    }


}