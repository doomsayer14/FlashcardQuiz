package vyesman.flashcardquiz.configuration;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class JacksonConfiguration {

    //bean for objectMapper in case we want to use mapper for other entities.
    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }
}
