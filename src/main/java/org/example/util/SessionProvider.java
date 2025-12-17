package org.example.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SessionProvider {

    public static SessionFactory sessionConnect() {
        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");
        return config.buildSessionFactory();
    }

}
