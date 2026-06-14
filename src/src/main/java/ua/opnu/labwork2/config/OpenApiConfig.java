package src.main.java.ua.opnu.labwork2.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Система управління бібліотечним фондом")
                        .version("1.0.0")
                        .description("Backend-сервіс для автоматизації обліку книг, авторів, читачів та контролю видачі літератури. " +
                                "Розроблено студентом групи УП-241.")
                        .contact(new Contact()
                                .name("Кафедра Інформаційних Систем")
                                .email("student@opnu.ua")));
    }
}