package com.abayomi.mentormanager.repository;

import com.abayomi.mentormanager.config.MongoDBConfig;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class UserRepository {

    private final MongoCollection<Document> collection =
            MongoDBConfig.getDatabase().getCollection("users");

    public Document findByEmail(String email) {
        return collection.find(new Document("email", email)).first();
    }
}
