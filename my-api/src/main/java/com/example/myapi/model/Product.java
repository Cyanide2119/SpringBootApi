package com.example.myapi.model;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;
import lombok.Data; // This tool automatically creates Getters/Setters for us!

@Data
@DynamoDbBean
public class Product {
    private String id;
    private String name;
    private Double price;

    // We must explicitly tell DynamoDB which field is the "ID" (Key)
    @DynamoDbPartitionKey
    public String getId() {
        return id;
    }
}