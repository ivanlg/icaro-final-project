package com.ivanbazan.utils.common;

import io.github.cdimascio.dotenv.Dotenv;

public class AppConfig {
    private static AppConfig instance;
    private final Dotenv dotenv;

    private AppConfig() {
        dotenv = Dotenv.load();
    }

    public static synchronized AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public String get(String key) {
        String value = dotenv.get(key);
        if (value == null) {
            value = System.getenv(key);
        }
        return value;
    }
}
