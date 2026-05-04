package com.projetsante.authentication.config;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Initialise la base de donnÃ©es PostgreSQL trÃ¨s tÃ´t via BeanFactoryPostProcessor.
 * S'exÃ©cute avant la crÃ©ation de tous les beans, y compris avant Flyway.
 * CrÃ©e la base de donnÃ©es si elle n'existe pas.
 */
@Component
public class DataSourceInitializer implements BeanFactoryPostProcessor, Ordered {

    private static final String DB_HOST = env("DB_HOST", "localhost");
    private static final String DB_PORT = env("DB_PORT", "5432");
    private static final String DB_NAME = env("DB_NAME", "sante_db");
    private static final String DB_USER = env("DB_USERNAME", "postgres");
    private static final String DB_PASSWORD = env("DB_PASSWORD", "aiyohzah9T");

    private static String env(String name, String fallback) {
        String v = System.getenv(name);
        return (v != null && !v.isEmpty()) ? v : fallback;
    }

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
        ensureDatabaseExists();
    }

    @Override
    public int getOrder() {
        // ExÃ©cuter avec la plus haute prioritÃ© (ordre le plus bas)
        return Ordered.HIGHEST_PRECEDENCE;
    }

    private void ensureDatabaseExists() {
        String postgresUrl = String.format("jdbc:postgresql://%s:%s/postgres", DB_HOST, DB_PORT);
        
        try {
            // Charger le driver PostgreSQL
            Class.forName("org.postgresql.Driver");
            
            // Connexion Ã  la BD par dÃ©faut 'postgres' 
            try (Connection conn = DriverManager.getConnection(postgresUrl, DB_USER, DB_PASSWORD)) {
                // VÃ©rifier si la base de donnÃ©es existe
                try (Statement stmt = conn.createStatement()) {
                    String checkQuery = "SELECT 1 FROM pg_database WHERE datname = '" + DB_NAME + "'";
                    ResultSet rs = stmt.executeQuery(checkQuery);
                    
                    if (!rs.next()) {
                        // La base n'existe pas, la crÃ©er
                        try (Statement createStmt = conn.createStatement()) {
                            createStmt.execute("CREATE DATABASE " + DB_NAME);
                            System.out.println("\nâœ“ Base de donnÃ©es '" + DB_NAME + "' crÃ©Ã©e avec succÃ¨s.\n");
                        }
                    } else {
                        System.out.println("\nâœ“ Base de donnÃ©es '" + DB_NAME + "' existe dÃ©jÃ .\n");
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("\nâš  Erreur lors de l'initialisation de la base de donnÃ©es: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
