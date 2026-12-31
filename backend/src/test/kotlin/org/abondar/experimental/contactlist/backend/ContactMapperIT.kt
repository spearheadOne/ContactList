package org.abondar.experimental.contactlist.backend

import org.abondar.experimental.contactlist.backend.contact.Contact
import org.abondar.experimental.contactlist.backend.contact.ContactMapper
import org.junit.jupiter.api.Test
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.annotation.Import
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.jdbc.core.JdbcTemplate
import org.testcontainers.junit.jupiter.Testcontainers
import java.util.UUID
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@MybatisTest
@Import(PostgresTestConfiguration::class)
@Testcontainers(disabledWithoutDocker = true)
class ContactMapperIT @Autowired constructor(
    private val mapper: ContactMapper,
    private val jdbc: JdbcTemplate
) {

    @Test
    fun `insert returns generated fields and preserves leading zeroes`() {
        val input = contact(accountId())
        val saved = mapper.insert(input)
        val id = assertNotNull(saved.id)
        val created = assertNotNull(saved.createdAt)
        assertEquals(input.copy(id = id, createdAt = created, updatedAt = created), saved)
        assertEquals(saved, mapper.findById(id, input.accountId))
    }

    @Test
    fun `list returns only the owner's contacts and allows shared phone numbers`() {
        val owner = accountId()
        val other = accountId()
        assertEquals(emptyList(), mapper.findAllByAccountId(owner))

        val first = mapper.insert(contact(owner))
        val second = mapper.insert(contact(owner).copy(firstName = "Grace"))
        val third = mapper.insert(contact(other))
        assertEquals(setOf(first, second), mapper.findAllByAccountId(owner).toSet())
        assertEquals(listOf(third), mapper.findAllByAccountId(other))
    }

    @Test
    fun `update returns the edited row and supports clearing the picture and favorite`() {
        val saved = mapper.insert(contact(accountId()))
        val id = assertNotNull(saved.id)
        jdbc.update("UPDATE contacts SET updated_at = 'epoch' WHERE id = ?", id)
        val edited = saved.copy(
            firstName = "Grace",
            lastName = "Hopper",
            dialingCode = "1",
            phoneNumber = "2025550123",
            pictureUrl = "https://example.com/photo.jpg",
            favorite = true
        )
        // CURRENT_TIMESTAMP stays constant throughout the test transaction.
        assertEquals(edited, mapper.update(edited))
        assertEquals(edited, mapper.findById(id, saved.accountId))

        val cleared = edited.copy(pictureUrl = null, favorite = false)
        assertEquals(cleared, mapper.update(cleared))
        assertEquals(cleared, mapper.findById(id, saved.accountId))
    }

    @Test
    fun `another account cannot read update or delete a contact`() {
        val saved = mapper.insert(contact(accountId()))
        val id = assertNotNull(saved.id)
        val other = accountId()
        assertNull(mapper.findById(id, other))
        assertNull(mapper.update(saved.copy(accountId = other, firstName = "Changed")))
        assertEquals(0, mapper.deleteById(id, other))
        assertEquals(saved, mapper.findById(id, saved.accountId))
    }

    @Test
    fun `delete removes only the requested contact and update cannot recreate it`() {
        val owner = accountId()
        val saved = mapper.insert(contact(owner))
        val sibling = mapper.insert(contact(owner))
        val id = assertNotNull(saved.id)
        assertEquals(1, mapper.deleteById(id, owner))
        assertEquals(0, mapper.deleteById(id, owner))
        assertNull(mapper.update(saved))
        assertNull(mapper.findById(id, owner))
        assertEquals(listOf(sibling), mapper.findAllByAccountId(owner))
    }

    @Test
    fun `insert rejects an unknown owner`() {
        assertFailsWith<DataIntegrityViolationException> {
            mapper.insert(contact(UUID.randomUUID()))
        }
    }

    @Test
    fun `deleting an account cascades only to its contacts`() {
        val owner = accountId()
        mapper.insert(contact(owner))
        val other = mapper.insert(contact(accountId()))
        jdbc.update("DELETE FROM accounts WHERE id = ?", owner)
        assertEquals(emptyList(), mapper.findAllByAccountId(owner))
        assertEquals(listOf(other), mapper.findAllByAccountId(other.accountId))
    }

    private fun accountId(): UUID = checkNotNull(jdbc.queryForObject(
        "INSERT INTO accounts (subject, first_name, last_name) VALUES (gen_random_uuid(), 'Test', 'Owner') RETURNING id",
        UUID::class.java
    ))

    private fun contact(owner: UUID) = Contact(
        accountId = owner,
        firstName = "Ada",
        dialingCode = "49",
        phoneNumber = "0123456789"
    )
}
