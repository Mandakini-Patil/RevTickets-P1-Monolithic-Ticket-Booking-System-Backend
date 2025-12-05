package com.revtickets.model.mongo;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "reviews")
@Data
public class Review {

    @Id
    private String id;

    private Long eventId;

    private Long userId;

    private int rating;

    private String comment;
}
