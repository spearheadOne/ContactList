package org.abondar.experimental.contactlist.backend.contact

import org.apache.ibatis.annotations.AutomapConstructor
import java.time.Instant
import java.util.UUID

data class Contact @AutomapConstructor constructor(
    val accountId: UUID,
    val firstName: String,
    val dialingCode: String,
    val phoneNumber: String,
    val lastName: String = "",
    val pictureUrl: String? = null,
    val favorite: Boolean = false,
    val id: UUID? = null,
    val createdAt: Instant? = null,
    val updatedAt: Instant? = null
)
