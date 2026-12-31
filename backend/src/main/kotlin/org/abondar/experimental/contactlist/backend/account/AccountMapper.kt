package org.abondar.experimental.contactlist.backend.account

import org.apache.ibatis.annotations.Mapper
import org.apache.ibatis.annotations.Param
import java.util.UUID

@Mapper
interface AccountMapper {
    fun insertIfAbsent(account: Account): Int

    fun findBySubject(@Param("subject") subject: UUID): Account?

    fun update(account: Account): Int

    fun deleteById(@Param("subject") subject: UUID): Int
}