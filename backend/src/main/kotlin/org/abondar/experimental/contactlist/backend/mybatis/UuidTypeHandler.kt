package org.abondar.experimental.contactlist.backend.mybatis

import org.apache.ibatis.type.MappedTypes
import org.apache.ibatis.type.ObjectTypeHandler
import java.util.UUID

// The PostgreSQL JDBC driver reads and writes UUIDs directly via getObject/setObject.
@MappedTypes(UUID::class)
class UuidTypeHandler : ObjectTypeHandler()
