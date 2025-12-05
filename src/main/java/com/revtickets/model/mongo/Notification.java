package com.revtickets.model.mongo;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "notifications")
@Data
public class Notification {

    @Id
    private String id;

    private Long userId;

    private String message;

    private boolean read;
}
