package br.com.agro.agroconsorcio.infra.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {

        return new WebMvcConfigurer() {

            @Override
            public void addCorsMappings(CorsRegistry registry) {

                registry.addMapping("/**")
//                        .allowedOrigins("http://localhost:5173")
                        .allowedOrigins(
                                "http://localhost:5173",
                                "http://localhost:5174",
                                "http://localhost:5175",

//                                acesso pelo celular
                                "http://192.168.100.69:5173",
                                "http://192.168.100.69:5174",
                                "http://192.168.100.69:5175",

                                "https://racing-reunion-incentives-complications.trycloudflare.com" // para acesso remoto
                        )
                        .allowedMethods("*")
                        .allowedHeaders("*");
            }
        };
    }
}