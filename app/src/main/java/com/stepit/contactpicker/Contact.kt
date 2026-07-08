package com.stepit.contactpicker

/** One row in the contacts list. [phone] is null when the contact has no number saved. */
data class Contact(val id: Long, val name: String, val phone: String?)
