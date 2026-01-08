package com.city.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Global configuration class for setting up middleware like CORS.
 * This handles the "app.use()" middleware setup from server.js.
 */
@Configuration
public class ApplicationConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // This configuration enables the frontend to talk to the backend,
        // replacing the CORS middleware you had in server.js.
        registry.addMapping("/**") // Apply to all API endpoints
                // This should match the URL where your frontend is running
                // Add all development host:port combinations here (e.g., VS Code Live Server default)
                .allowedOrigins(
                    "http://127.0.0.1:5500", 
                    "http://localhost:3000"
                )
                // Allows the methods used by your frontend
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                // Allows all headers, including Authorization (for JWT)
                .allowedHeaders("*")
                .allowCredentials(true);
    }
    
    // Spring Boot automatically handles the body parser (app.use(express.json()))
    // and other essential middleware for you.
}