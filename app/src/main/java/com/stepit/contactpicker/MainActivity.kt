package com.stepit.contactpicker

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.stepit.contactpicker.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val contactAdapter = ContactAdapter()

    // ═══ TODO 2 ═════════════════════════════════════════════════
    // Register an ActivityResultLauncher<String> here using
    // ActivityResultContracts.RequestPermission().
    // The callback receives a Boolean. Handle all three outcomes:
    //   granted            → loadContacts()
    //   denied, can re-ask → showRationaleDialog()
    //   permanently denied → showPermanentlyDeniedSnackbar()
    // HINT: inside this callback, how do you tell the last two apart?
    //       (Think about what shouldShowRequestPermissionRationale()
    //        returning FALSE must mean *here*.)
    // ⚠️  This must be a PROPERTY of the Activity — not created
    //     inside onClick. Why? (Worksheet question B2.)
    // ════════════════════════════════════════════════════════════

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvContacts.adapter = contactAdapter
        binding.btnLoadContacts.setOnClickListener { onLoadContactsClicked() }
    }

    private fun onLoadContactsClicked() {
        // ═══ TODO 3 ═════════════════════════════════════════════
        // Implement the standard flow with a when-expression:
        //   1. Permission already granted?  → loadContacts()
        //      HINT: ContextCompat.checkSelfPermission(...)
        //   2. shouldShowRequestPermissionRationale(...) is true?
        //      → showRationaleDialog()
        //   3. else → launch the permission request (TODO 2)
        // ════════════════════════════════════════════════════════
        Toast.makeText(this, "TODO 3 not implemented yet", Toast.LENGTH_SHORT).show()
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
                // Wire this up once the launcher exists (TODO 2):
                // contactsPermissionLauncher.launch(Manifest.permission.READ_CONTACTS)
            }
            .setNegativeButton(R.string.rationale_not_now) { dialog, _ -> dialog.dismiss() }
            .show()
    }

    private fun showPermanentlyDeniedSnackbar() {
        // ═══ TODO 4 ═════════════════════════════════════════════
        // 1. Show a Snackbar: "Contacts access is turned off in
        //    Settings." with an action button "OPEN SETTINGS".
        //    HINT: the strings are already in strings.xml —
        //    R.string.denied_permanently, R.string.action_open_settings
        // 2. The action calls openAppSettings() below — implement
        //    it with Settings.ACTION_APPLICATION_DETAILS_SETTINGS
        //    and a "package:" Uri for THIS app.
        // ════════════════════════════════════════════════════════
    }

    private fun openAppSettings() {
        // TODO 4 (part 2) — see above.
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
