package com.rmat123.scspr.controller.config

import com.fasterxml.jackson.databind.{ObjectMapper, SerializationFeature}
import org.springframework.context.annotation.{Bean, Configuration}
import springfox.documentation.builders.{PathSelectors, RequestHandlerSelectors}
import springfox.documentation.spi.DocumentationType
import springfox.documentation.spring.web.json.JacksonModuleRegistrar
import springfox.documentation.spring.web.plugins.Docket
import springfox.documentation.swagger2.annotations.EnableSwagger2

@Configuration
@EnableSwagger2
class SwaggerConfig {
  @Bean
  def api(): Docket = {
    new Docket(DocumentationType.SWAGGER_2).select.apis(RequestHandlerSelectors.any).paths(PathSelectors.any).build
  }
  @Bean
  def swaggerJacksonModuleRegistrar(): JacksonModuleRegistrar = new JacksonModuleRegistrar {
    override def maybeRegisterModule(objectMapper: ObjectMapper): Unit = {
      objectMapper.enable(SerializationFeature.INDENT_OUTPUT)
    }
  }
}
