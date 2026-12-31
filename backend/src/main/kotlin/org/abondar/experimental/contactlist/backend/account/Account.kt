package org.abondar.experimental.contactlist.backend.account

import java.time.Instant
import java.util.UUID

data class Account(
    val id: UUID,
    val subject: UUID,
    val firstName: String,
    val lastName: String,
    val createdAt: Instant,
    val updatedAt: Instant
)
