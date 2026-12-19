package com.testapp.chapter2.dao;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class DBUtil {
    private static final EntityManagerFactory emf = buildEntityManagerFactory();

    private static EntityManagerFactory buildEntityManagerFactory() {
        Map<String, String> props = new HashMap<>();
        String dbUrl = System.getenv("DB_URL");
        String dbUser = System.getenv("DB_USER");
        String dbPassword = System.getenv("DB_PASSWORD");

        props.put("jakarta.persistence.jdbc.url",
                (dbUrl != null && !dbUrl.isBlank()) ? dbUrl : "jdbc:postgresql://localhost:5432/murach");
        props.put("jakarta.persistence.jdbc.user",
                (dbUser != null && !dbUser.isBlank()) ? dbUser : "postgres");
        if (dbPassword != null) {
            props.put("jakarta.persistence.jdbc.password", dbPassword);
        }

        return Persistence.createEntityManagerFactory("email_List", props);
    }

    public static EntityManagerFactory getEmFactory(){
        return emf;
    }
}

