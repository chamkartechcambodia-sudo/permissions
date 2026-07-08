package com.stepit.contactpicker

import android.content.ContentResolver
import android.provider.ContactsContract.CommonDataKinds.Phone

/**
 * Reads the phone's contact list through the Contacts content provider.
 *
 * Pre-written for you. You never need to edit this file.
 */
object ContactRepository {

    private val PROJECTION = arrayOf(
        Phone.CONTACT_ID,
        Phone.DISPLAY_NAME_PRIMARY,
        Phone.NUMBER
    )

    private const val SORT_ORDER = "${Phone.DISPLAY_NAME_PRIMARY} COLLATE NOCASE ASC"

    /** NOTE: This function assumes READ_CONTACTS is already granted.
     *  Calling it without the permission throws SecurityException.
     *  Checking the permission is YOUR job in MainActivity. */
    fun getContacts(contentResolver: ContentResolver): List<Contact> {
        // A contact can own several phone numbers, which means several rows here.
        // Keyed by contact id, so the first (alphabetically sorted) row wins.
        val byId = LinkedHashMap<Long, Contact>()

        contentResolver.query(Phone.CONTENT_URI, PROJECTION, null, null, SORT_ORDER)
            ?.use { cursor ->
                val idColumn = cursor.getColumnIndexOrThrow(Phone.CONTACT_ID)
                val nameColumn = cursor.getColumnIndexOrThrow(Phone.DISPLAY_NAME_PRIMARY)
                val numberColumn = cursor.getColumnIndexOrThrow(Phone.NUMBER)

                while (cursor.moveToNext()) {
                    val id = cursor.getLong(idColumn)
                    if (byId.containsKey(id)) continue

                    val name = cursor.getString(nameColumn) ?: continue
                    val number = cursor.getString(numberColumn)
                    byId[id] = Contact(id = id, name = name, phone = number)
                }
            }

        return byId.values.toList()
    }
}
