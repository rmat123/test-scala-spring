package com.rmat123.scspr.bean

import com.rmat123.scspr.entity.User
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.security.access.prepost.{PostAuthorize, PreAuthorize}
import org.springframework.stereotype.Service

@Service
class UserService(@Autowired private val userRepository: UserRepository) {
  @PreAuthorize("hasRole('admin')")
  def listUsers(): java.lang.Iterable[User] = {
    userRepository.findAll
  }

  @PreAuthorize("hasRole('admin')")
  //@PostAuthorize("returnObject.username==principal.username || hasRole('admin')")
  def getUser(id: Long): User = {
    userRepository.findById(id).get()
  }

  @PreAuthorize("hasRole('admin')")
  def createUser(users: User): Long = {
    userRepository.save(users)
    users.id
  }
}
