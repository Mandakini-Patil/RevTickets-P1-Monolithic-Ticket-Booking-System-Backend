package com.revtickets.repository;

import com.revtickets.model.mongo.Notification;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface NotificationRepository extends MongoRepository<Notification, String> {
}
