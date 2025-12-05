package com.revtickets.repository;

import com.revtickets.model.mongo.Review;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ReviewRepository extends MongoRepository<Review, String> {
}
