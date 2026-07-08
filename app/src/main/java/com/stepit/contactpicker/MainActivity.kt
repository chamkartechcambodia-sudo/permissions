package com.stepit.contactpicker

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.stepit.contactpicker.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val contactAdapter = ContactAdapter()

    // Registered once, while the Activity is being created. Android may destroy and
    // recreate this Activity while the system permission dialog is on screen, so the
    // launcher must already exist by the time the result comes back.
    private val contactsPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        when {
            isGranted -> loadContacts()
            shouldShowRequestPermissionRationale(Manifest.permission.READ_CONTACTS) ->
                showRationaleDialog()
            else -> showPermanentlyDeniedSnackbar()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvContacts.adapter = contactAdapter
        binding.btnLoadContacts.setOnClickListener { onLoadContactsClicked() }
    }

    private fun onLoadContactsClicked() {
        when {
            // 1. Already granted? Never cache this answer — the user can revoke it any time.
            ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS) ==
                PackageManager.PERMISSION_GRANTED -> loadContacts()

            // 2. Denied once before, and we may ask again: explain first, then ask.
            shouldShowRequestPermissionRationale(Manifest.permission.READ_CONTACTS) ->
                showRationaleDialog()

            // 3. Never asked before (or the OS will not show a dialog any more): just ask.
            else -> contactsPermissionLauncher.launch(Manifest.permission.READ_CONTACTS)
        }
    }

    private fun loadContacts() {
        val contacts = ContactRepository.getContacts(contentResolver)
        contactAdapter.submitList(contacts)
        binding.tvEmpty.visibility = if (contacts.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun showRationaleDialog() {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.rationale_title)
            .setMessage(R.string.rationale_message)
            .setPositiveButton(R.string.rationale_continue) { _, _ ->
                contactsPermissionLauncher.launch(Manifest.permission.READ_CONTACTS)
            }
            .setNegativeButton(R.string.rationale_not_now) { dialog, _ -> dialog.dismiss() }
            .show()
    }

    private fun showPermanentlyDeniedSnackbar() {
        Snackbar.make(binding.root, R.string.denied_permanently, Snackbar.LENGTH_LONG)
            .setAction(R.string.action_open_settings) { openAppSettings() }
            .show()
    }

    private fun openAppSettings() {
        val intent = Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.fromParts("package", packageName, null)
        )
        startActivity(intent)
    }

    // Checkpoint 4: why is this needed? What happens without it?
    override fun onResume() {
        super.onResume()
        val granted = ContextCompat.checkSelfPermission(
            this, Manifest.permission.READ_CONTACTS
        ) == PackageManager.PERMISSION_GRANTED

        if (granted && contactAdapter.currentList.isEmpty()) {
            loadContacts()
        }
    }
}
