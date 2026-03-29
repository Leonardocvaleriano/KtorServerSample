package com.example
import kotlinx.serialization.*
@Serializable
data class VersionUpdateResponse(
    val isUpdateRequired:Boolean,
)
