package com.rmat123.scspr.bean

import com.rmat123.scspr.entity.User
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

@Repository
trait UserRepository extends CrudRepository[User, Long] {
  def findUserByUsername(username: String): User
}
