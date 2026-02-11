package com.example.netlibrary.domain.model

import android.R
import android.net.Uri

data class ResponseRegister (
    val id: String,
    val collectionId: String,
    val collectionName	: String,
    val created	: String,
    val emailVisibility	: Boolean,
    val firstname: String,
    val lastname	: String,
    val secondnam : String,
    val updated	: String,
    val verified	: Boolean,
    val datebirthday	: String,
    val gender	: String,
    )
