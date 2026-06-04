package com.indivaragroup.jdt17.spring.dasar.configuration;


public class DatabaseConfiguration {
    private static DatabaseConfiguration database;

    private DatabaseConfiguration(){

    }

    public static DatabaseConfiguration getInstance(){
        if (database == null){
            database = new DatabaseConfiguration();
        }

        return database;
    }
}
