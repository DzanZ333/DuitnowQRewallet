package com.example.duitnowwallet.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profiles")
data class ProfileEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val type: String = "Personal",
    val avatarUri: String? = null,
    val isContact: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
