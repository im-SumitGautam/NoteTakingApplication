package com.example.notestakingapplicaiton.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(tableName = "notes")
@Parcelize
data class Note(
    @PrimaryKey(autoGenerate = true)
    var id : Int,
    var noteTitle : String,
    var noteBody : String

): Parcelable


/**
 * Parcelable
 * Parcelable is a interface that a class implementation to be passed within an intent from an
 * activity to another one.
 * This way transporting data from one activity to another one by default Parcelable will need to
 * override two functions.
 * The describe contents function and write to parcel
 * In kotlin we don't override describe contents function and write to parcel functions
 * we use annotation @Parcelize will tell an Android studio and kotlin compiler to generate and write
 * to parcel and describe contents function as well create factory class automatically
 */