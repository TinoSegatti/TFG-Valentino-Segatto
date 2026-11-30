package com.reforma.domain.config;

import java.util.ArrayList;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class CorsConfig {

    @Bean
    CorsConfigurationSource corsConfigurationSource(ReformaProperties properties, Environment env) {
        var config = new CorsConfiguration();
        var origenes = new ArrayList<>(List.of(properties.frontendUrl()));
        // Solo dev: ng serve puede usar 4201+ si 4200 está ocupado (p. ej. contenedor web).
        if (env.acceptsProfiles(Profiles.of("dev"))) {
            origenes.addAll(List.of("http://localhost:*", "http://127.0.0.1:*"));
        }
        config.setAllowedOriginPatterns(origenes);
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);
        var source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
