package com.mycompany.hibernate.util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class HibernateUtil {

    /** Única instancia (Singleton) — se crea al cargar la clase. */
    private static final SessionFactory SESSION_FACTORY = build();

    private static SessionFactory build() {
        try {
            // 1. Lee la configuración de hibernate.cfg.xml
            StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                    .configure("hibernate.cfg.xml")
                    .build();

            // 2. Construye los metadatos (clases @Entity registradas)
            Metadata metadata = new MetadataSources(registry)
                    .getMetadataBuilder()
                    .build();

            // 3. Crea la SessionFactory
            return metadata.getSessionFactoryBuilder().build();

        } catch (Throwable t) {
            t.printStackTrace();
            throw new ExceptionInInitializerError(t);
        }
    }

    /**
     * Devuelve la única instancia de SessionFactory.
     * Desde cualquier parte: HibernateUtil.getSessionFactory().openSession();
     */
    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }
}