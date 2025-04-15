package com.rmat123.scspr.bean

import com.rmat123.scspr.entity.Users
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.security.access.prepost.{PostAuthorize, PreAuthorize}
import org.springframework.stereotype.Service

import scala.collection.JavaConverters.iterableAsScalaIterableConverter;

@Service
class UserService(@Autowired private val userRepository: UserRepository) {
  //@PreAuthorize("hasRole('admin')")
  def listUsers(): Iterable[Users] = {
    userRepository.findAll.asScala
  }

 // @PreAuthorize("hasRole('user')")
  //@PostAuthorize("returnObject.username==principal.username || hasRole('admin')")
  def getUser(id: Long): Users = {
    userRepository.findById(id).get()
  }

  //@PreAuthorize("hasRole('admin')")
  def createUser(users: Users): Long = {
    userRepository.save(users)
    users.id
  }
}
