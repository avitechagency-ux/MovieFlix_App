package com.shalenmathew.movieflix.presentation.settings

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.shalenmathew.movieflix.R
import com.shalenmathew.movieflix.databinding.FragmentAboutMeBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AboutMeFragment : Fragment() {

    private var _binding: FragmentAboutMeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAboutMeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        setupItems()
    }

    private fun setupItems() {
        // Website
        binding.itemWebsite.itemSettingTitle.text = getString(R.string.website)
        binding.itemWebsite.itemSettingIcon.setImageResource(R.drawable.ic_website)
        binding.itemWebsite.root.setOnClickListener {
            openUrl(WEBSITE_URL, getString(R.string.website))
        }

        // TikTok
        binding.itemTiktok.itemSettingTitle.text = getString(R.string.tiktok)
        binding.itemTiktok.itemSettingIcon.setImageResource(R.drawable.ic_tiktok)
        binding.itemTiktok.root.setOnClickListener {
            openUrl(TIKTOK_URL, getString(R.string.tiktok))
        }

        // WhatsApp
        binding.itemWhatsapp.itemSettingTitle.text = getString(R.string.whatsapp)
        binding.itemWhatsapp.itemSettingIcon.setImageResource(R.drawable.ic_whatsapp)
        binding.itemWhatsapp.root.setOnClickListener {
            openUrl(WHATSAPP_URL, getString(R.string.whatsapp))
        }
    }

    private fun openUrl(url: String, label: String) {
        val ctx = context ?: return
        if (url.isBlank()) {
            Toast.makeText(
                ctx,
                getString(R.string.link_not_configured, label),
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(
                ctx,
                getString(R.string.link_not_configured, label),
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val WEBSITE_URL = ""
        private const val TIKTOK_URL = ""
        private const val WHATSAPP_URL = ""
    }
}