package com.shalenmathew.movieflix.presentation.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.shalenmathew.movieflix.R
import com.shalenmathew.movieflix.databinding.FragmentSettingsBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupSettingsItems()
        setupFooter()
    }

    private fun setupFooter() {
        binding.tvFooter.text = getString(R.string.made_by_shalen_mathew)
    }

    private fun setupSettingsItems() {
        // Account
        binding.itemAccount.itemSettingTitle.text = getString(R.string.account)
        binding.itemAccount.itemSettingIcon.setImageResource(R.drawable.ic_account_circle)
        binding.itemAccount.root.setOnClickListener {
            findNavController().navigate(R.id.action_settingsFragment_to_accountFragment)
        }

        // Troubleshoot
        binding.itemTroubleshoot.itemSettingTitle.text = getString(R.string.learn_how_to_use)
        binding.itemTroubleshoot.itemSettingIcon.setImageResource(R.drawable.ic_troubleshoot)
        binding.itemTroubleshoot.root.setOnClickListener {
            findNavController().navigate(R.id.action_settingsFragment_to_howToUseFragment)
        }

        // Language
        binding.itemLanguage.itemSettingTitle.text = getString(R.string.change_language)
        binding.itemLanguage.itemSettingIcon.setImageResource(R.drawable.ic_language)
        binding.itemLanguage.root.setOnClickListener {
            findNavController().navigate(R.id.action_settingsFragment_to_languageFragment)
        }

        // About Me
        binding.itemAboutMe.itemSettingTitle.text = getString(R.string.about_me)
        binding.itemAboutMe.itemSettingIcon.setImageResource(R.drawable.user_outline)
        binding.itemAboutMe.root.setOnClickListener {
            findNavController().navigate(R.id.action_settingsFragment_to_aboutMeFragment)
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}