package org.abondar.experimental.contactlist.backend.contact

import org.apache.ibatis.annotations.Mapper
import org.apache.ibatis.annotations.Param
import java.util.UUID

@Mapper
interface ContactMapper {
    fun insert(contact: Contact): Contact

    fun findById(@Param("id") id: UUID, @Param("accountId") accountId: UUID): Contact?

    fun findAllByAccountId(@Param("accountId") accountId: UUID): List<Contact>

    fun update(contact: Contact): Contact?

    fun deleteById(@Param("id") id: UUID, @Param("accountId") accountId: UUID): Int
}
