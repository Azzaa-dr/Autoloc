package esprit.tn.tpautoloc.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("AutoLoc API")
                        .version("1.0.0")
                        .description("Documentation API pour l'application de gestion de location de véhicules AutoLoc")
                        .contact(new Contact()
                                .name("Yasmine Benslimene")
                                .email("yasmine@autoloc.tn")
                                .url("https://github.com/yassminebenslimene/AutoLoc"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
