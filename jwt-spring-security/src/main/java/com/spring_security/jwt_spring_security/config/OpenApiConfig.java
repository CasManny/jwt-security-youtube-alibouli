package com.spring_security.jwt_spring_security.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(info = @Info(
        contact = @Contact(
                name = "Spring security asymmetric encryption demo",
                email = "johndoe@gmail.com",
                url = "https://github.com"
        ),
        description = "OpenApi documentation for spring asymmetric encryption with jwt",
        title = "OpenApi Specification",
        version = "1.0",
        license = @License(
                name = "Licence name",
                url = "mebibyte.com/licence"
        ),
        termsOfService = "Website.com/terms"

),
        servers = {
        @Server(
                url = "http://localhost:8080",
                description = "Development server"
        ),
                @Server(
                        url = "",
                        description = "Production environment"
                )
        },
        security = {
        @SecurityRequirement(name= "bearerAuth")
        }

)

@SecurityScheme(
        name = "bearerAuth",
        scheme = "bearer",
        description = "JWT AUTH DESCRIPTION",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class OpenApiConfig {

}
