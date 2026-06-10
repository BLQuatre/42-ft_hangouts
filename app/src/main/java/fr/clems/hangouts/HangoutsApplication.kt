package fr.clems.hangouts

import android.app.Application
import fr.clems.hangouts.data.ContactDatabase
import fr.clems.hangouts.data.ContactRepository

class HangoutsApplication : Application() {
    val database by lazy { ContactDatabase.getDatabase(this) }
    val repository by lazy { ContactRepository(database.contactDao()) }
}
