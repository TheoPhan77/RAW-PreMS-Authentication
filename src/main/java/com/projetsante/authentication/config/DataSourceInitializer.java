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
 * Initialise la base de données PostgreSQL très tôt via BeanFactoryPostProcessor.
 * S'exécute avant la création de tous les beans, y compris avant Flyway.
 * Crée la base de données si elle n'existe pas.
 */
@Component
public class DataSourceInitializer implements BeanFactoryPostProcessor, Ordered {

    private static final String DB_HOST = "localhost";
    private static final String DB_PORT = "5432";
    private static final String DB_NAME = "sante_db";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "aiyohzah9T";

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
        ensureDatabaseExists();
    }

    @Override
    public int getOrder() {
        // Exécuter avec la plus haute priorité (ordre le plus bas)
        return Ordered.HIGHEST_PRECEDENCE;
    }

    private void ensureDatabaseExists() {
        String postgresUrl = String.format("jdbc:postgresql://%s:%s/postgres", DB_HOST, DB_PORT);
        
        try {
            // Charger le driver PostgreSQL
            Class.forName("org.postgresql.Driver");
            
            // Connexion à la BD par défaut 'postgres' 
            try (Connection conn = DriverManager.getConnection(postgresUrl, DB_USER, DB_PASSWORD)) {
                // Vérifier si la base de données existe
                try (Statement stmt = conn.createStatement()) {
                    String checkQuery = "SELECT 1 FROM pg_database WHERE datname = '" + DB_NAME + "'";
                    ResultSet rs = stmt.executeQuery(checkQuery);
                    
                    if (!rs.next()) {
                        // La base n'existe pas, la créer
                        try (Statement createStmt = conn.createStatement()) {
                            createStmt.execute("CREATE DATABASE " + DB_NAME);
                            System.out.println("\n✓ Base de données '" + DB_NAME + "' créée avec succès.\n");
                        }
                    } else {
                        System.out.println("\n✓ Base de données '" + DB_NAME + "' existe déjà.\n");
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("\n⚠ Erreur lors de l'initialisation de la base de données: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
