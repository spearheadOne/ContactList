package org.abondar.experimental.contactlist.backend

import org.abondar.experimental.contactlist.backend.account.Account
import org.abondar.experimental.contactlist.backend.account.AccountMapper
import org.junit.jupiter.api.Test
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.annotation.Import
import org.springframework.jdbc.core.JdbcTemplate
import org.testcontainers.junit.jupiter.Testcontainers
import java.time.Instant
import java.util.UUID
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@MybatisTest
@Import(PostgresTestConfiguration::class)
@Testcontainers(disabledWithoutDocker = true)
class AccountMapperIT @Autowired constructor(
    private val mapper: AccountMapper,
    private val jdbc: JdbcTemplate
) {

    @Test
    fun `insert generates an id and timestamps and maps the account by subject`() {
        val account = account()
        val initialId = account.id
        assertEquals(1, mapper.insertIfAbsent(account))

        val saved = assertNotNull(mapper.findBySubject(account.subject))
        assertNotEquals(initialId, saved.id)
        assertNotEquals(Instant.EPOCH, saved.createdAt)
        assertEquals(saved.createdAt, saved.updatedAt)
        assertEquals(account.copy(createdAt = saved.createdAt, updatedAt = saved.updatedAt), saved)
    }

    @Test
    fun `duplicate subject preserves the existing profile`() {
        val saved = insertAccount()
        assertEquals(0, mapper.insertIfAbsent(saved.copy(firstName = "Other")))
        assertEquals(saved, mapper.findBySubject(saved.subject))
    }

    @Test
    fun `update changes only the matching profile`() {
        val saved = insertAccount()
        val other = insertAccount()
        // CURRENT_TIMESTAMP is constant within the test transaction.
        jdbc.update("UPDATE accounts SET updated_at = 'epoch' WHERE id = ?", saved.id)
        val edited = saved.copy(firstName = "Grace", lastName = "Hopper", updatedAt = Instant.EPOCH)
        assertEquals(1, mapper.update(edited))
        val updated = assertNotNull(mapper.findBySubject(saved.subject))
        assertEquals(saved.copy(firstName = "Grace", lastName = "Hopper"), updated)
        assertEquals(other, mapper.findBySubject(other.subject))
    }

    @Test
    fun `delete removes only the account with the supplied subject`() {
        val saved = insertAccount()
        val other = insertAccount()
        assertEquals(1, mapper.deleteById(saved.subject))
        assertNull(mapper.findBySubject(saved.subject))
        assertEquals(other, mapper.findBySubject(other.subject))
    }

    @Test
    fun `unknown subject returns no account and affects no rows`() {
        val missing = account()
        assertNull(mapper.findBySubject(missing.subject))
        assertEquals(0, mapper.update(missing))
        assertEquals(0, mapper.deleteById(missing.subject))
    }

    private fun insertAccount(): Account {
        val account = account()
        assertEquals(1, mapper.insertIfAbsent(account))
        return assertNotNull(mapper.findBySubject(account.subject))
    }

    private fun account() = Account(
        id = UUID.randomUUID(),
        subject = UUID.randomUUID(),
        firstName = "Ada",
        lastName = "Lovelace",
        createdAt = Instant.EPOCH,
        updatedAt = Instant.EPOCH
    )
}
