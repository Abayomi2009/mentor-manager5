package com.abayomi.mentormanager.database;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

public class MongoConnection {

    private static final String URI = "mongodb://localhost:27017";
    private static MongoClient client;

    public static MongoClient getClient() {
        if (client == null) {
            client = MongoClients.create(URI);
        }
        return client;
}
}