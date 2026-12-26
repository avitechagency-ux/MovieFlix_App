package com.shalenmathew.movieflix.presentation.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText
import com.shalenmathew.movieflix.R
import com.shalenmathew.movieflix.core.utils.DataStoreReference
import com.shalenmathew.movieflix.data.local_storage.CustomListDao
import com.shalenmathew.movieflix.data.local_storage.MovieDao
import com.shalenmathew.movieflix.data.local_storage.SeriesTrackingDao
import com.shalenmathew.movieflix.databinding.FragmentAccountBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class AccountFragment : Fragment() {

    private var _binding: FragmentAccountBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var movieDao: MovieDao

    @Inject
    lateinit var seriesTrackingDao: SeriesTrackingDao

    @Inject
    lateinit var customListDao: CustomListDao

    private var currentName: String = ""
    private var currentEmail: String = ""
    private var currentGenre: String = ""
    private var currentRegion: String = "United States (US)"

    private val availableRegions = arrayOf(
        "United States (US)",
        "Uganda (UG)",
        "United Kingdom (UK)",
        "India (IN)",
        "Germany (DE)",
        "France (FR)",
        "Spain (ES)",
        "Canada (CA)"
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAccountBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnEditProfile.setOnClickListener {
            showEditProfileDialog()
        }

        binding.cardRegion.setOnClickListener {
            showRegionPickerDialog()
        }

        binding.cardResetProfile.setOnClickListener {
            showResetConfirmationDialog()
        }

        observeProfile()
        loadLibraryStats()
    }

    private fun observeProfile() {
        val appContext = requireContext().applicationContext
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                combine(
                    DataStoreReference.getAccountName(appContext),
                    DataStoreReference.getAccountEmail(appContext),
                    DataStoreReference.getAccountFavoriteGenre(appContext),
                    DataStoreReference.getAccountRegion(appContext)
                ) { name, email, genre, region ->
                    AccountUiModel(name, email, genre, region)
                }.collect { profile ->
                    currentName = profile.name
                    currentEmail = profile.email
                    currentGenre = profile.genre
                    currentRegion = profile.region

                    val displayName = profile.name.ifBlank { getString(R.string.account_guest_name) }
                    binding.tvAccountName.text = displayName
                    binding.tvAvatarInitials.text = computeInitials(displayName)
                    binding.tvAccountEmail.text =
                        profile.email.ifBlank { getString(R.string.account_guest_subtitle) }
                    binding.tvAccountGenreBadge.text =
                        profile.genre.ifBlank { getString(R.string.account_local_badge) }
                    binding.tvSelectedRegion.text = profile.region
                }
            }
        }
    }

    private fun loadLibraryStats() {
        viewLifecycleOwner.lifecycleScope.launch {
            val watchlistCount = movieDao.getAllWatchListDataSync().size
            val favCount = movieDao.getAllFavMoviesSync().size
            val trackedCount = seriesTrackingDao.getAllTrackedSeries().first().size
            val listsCount = customListDao.getAllLists().first().size

            _binding?.apply {
                tvStatWatchlist.text = watchlistCount.toString()
                tvStatFavorites.text = favCount.toString()
                tvStatTracked.text = trackedCount.toString()
                tvStatLists.text = listsCount.toString()
            }
        }
    }

    private fun showEditProfileDialog() {
        val ctx = context ?: return
        val dialogView = layoutInflater.inflate(R.layout.dialog_edit_account, null)
        val nameInput = dialogView.findViewById<TextInputEditText>(R.id.et_account_name)
        val emailInput = dialogView.findViewById<TextInputEditText>(R.id.et_account_email)
        val genreInput = dialogView.findViewById<TextInputEditText>(R.id.et_account_genre)

        nameInput.setText(currentName.ifBlank { getString(R.string.account_guest_name) })
        emailInput.setText(currentEmail)
        genreInput.setText(currentGenre)

        MaterialAlertDialogBuilder(ctx, R.style.TrackingAlertDialog)
            .setTitle(R.string.account_edit_profile)
            .setView(dialogView)
            .setPositiveButton(R.string.account_save) { _, _ ->
                val newName = nameInput.text?.toString().orEmpty()
                val newEmail = emailInput.text?.toString().orEmpty()
                val newGenre = genreInput.text?.toString().orEmpty()
                viewLifecycleOwner.lifecycleScope.launch {
                    DataStoreReference.saveAccountProfile(
                        ctx.applicationContext,
                        newName,
                        newEmail,
                        newGenre
                    )
                    context?.let {
                        Toast.makeText(it, R.string.account_profile_updated, Toast.LENGTH_SHORT).show()
                    }
                }
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    private fun showRegionPickerDialog() {
        val ctx = context ?: return
        val checkedIndex = availableRegions.indexOf(currentRegion).coerceAtLeast(0)

        MaterialAlertDialogBuilder(ctx, R.style.TrackingAlertDialog)
            .setTitle(R.string.account_streaming_region)
            .setSingleChoiceItems(availableRegions, checkedIndex) { dialog, which ->
                val selected = availableRegions[which]
                viewLifecycleOwner.lifecycleScope.launch {
                    DataStoreReference.setAccountRegion(ctx.applicationContext, selected)
                }
                dialog.dismiss()
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    private fun showResetConfirmationDialog() {
        val ctx = context ?: return
        MaterialAlertDialogBuilder(ctx, R.style.TrackingAlertDialog)
            .setTitle(R.string.account_reset_confirm_title)
            .setMessage(R.string.account_reset_confirm_msg)
            .setPositiveButton(R.string.account_reset_profile) { _, _ ->
                viewLifecycleOwner.lifecycleScope.launch {
                    DataStoreReference.resetAccountProfile(ctx.applicationContext)
                    context?.let {
                        Toast.makeText(it, R.string.account_profile_reset, Toast.LENGTH_SHORT).show()
                    }
                }
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    private fun computeInitials(name: String): String {
        val parts = name.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        return when {
            parts.size >= 2 -> "${parts[0].first().uppercaseChar()}${parts[1].first().uppercaseChar()}"
            parts.size == 1 -> parts[0].take(2).uppercase()
            else -> "BF"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private data class AccountUiModel(
        val name: String,
        val email: String,
        val genre: String,
        val region: String
    )
}
