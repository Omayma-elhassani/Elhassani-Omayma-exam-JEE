package ma.elhassani.omayma.assurance;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.Components;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    @Bean
    public OpenAPI assuranceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Gestion des Contrats d'Assurance")
                        .description("API REST de gestion des contrats d'assurance (Automobile, Habitation, Santé) - " +
                                     "Examen JEE ENSET 2026")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Elhassani Omayma")
                                .email("omaymaelhassani2004@gmail.com"))
                        .license(new License().name("Academic Use").url("https://enset-media.ac.ma")))
                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME))
                .components(new Components()
                        .addSecuritySchemes(SECURITY_SCHEME_NAME,
                                new SecurityScheme()
                                        .name(SECURITY_SCHEME_NAME)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")));
    }
}
