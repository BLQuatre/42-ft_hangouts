package fr.clems.hangouts.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contacts")
data class Contact(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val firstName: String,
    val lastName: String,
    val company: String,
    val phone: String,
    val email: String,
    val birthday: String,
    val notes: String
)
