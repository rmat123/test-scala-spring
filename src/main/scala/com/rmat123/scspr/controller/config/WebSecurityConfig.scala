package com.rmat123.scspr.controller.config

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.annotation.Bean
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.{EnableWebSecurity, WebSecurityConfigurerAdapter}
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder

import javax.sql.DataSource

@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
class WebSecurityConfig(@Autowired val dataSource: DataSource) extends WebSecurityConfigurerAdapter {
  override def configure(http: HttpSecurity) = {
    http.csrf.disable
    http.authorizeRequests.antMatchers("/login", "/login/**", "/logout/**", "/api/**", "/users/**", "/console", "/console/**", "/console/", "/swagger-ui.html", "/**/*.css", "/**/*.js", "/**/*.png", "/configuration/**", "/swagger-resources", "/v2/**").permitAll
    http.authorizeRequests.anyRequest.authenticated
    http.formLogin
    http.logout.logoutUrl("/logout").invalidateHttpSession(true).deleteCookies("JSESSIONID").permitAll
  }

  @Bean override def userDetailsService: UserDetailsService = {
    val manager = new JdbcDaoImpl
    manager.setDataSource(dataSource)
    manager
  }

  @Bean def passwordEncoder: PasswordEncoder = new BCryptPasswordEncoder
  
}
