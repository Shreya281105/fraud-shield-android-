package com.fraudshield.app.db

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Table 1 — every incoming SMS that contains a URL.
 * localVerdict  = result of on-device checks (Check A/B/C)
 * serverVerdict = result that comes back from Harshit's backend
 * userFeedback  = 1 (user confirmed fraud) / 0 (user said safe) / null (no response yet)
 */
@Entity(tableName = "sms_log")
data class SmsLogEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val senderId: String,
    val smsBody: String,
    val extractedUrl: String,
    val timestamp: Long,
    val localVerdict: String,          // SAFE / FRAUD / SUSPICIOUS / PENDING
    val syncedToServer: Boolean = false,
    val jobId: String? = null,
    val serverVerdict: String? = null,
    val userFeedback: Int? = null
)
