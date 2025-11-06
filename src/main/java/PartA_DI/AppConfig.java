package PartA_DI;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public Course course() {
        return new Course("Spring Framework", "CS501");
    }

    @Bean
    public Student student() {
        return new Student("Abhinav Tiwari", course());
    }
}
