package com.example.myapi;

import com.example.myapi.model.Product;
import io.awspring.cloud.dynamodb.DynamoDbTemplate;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

@Configuration
public class DynamoDbConfig {
    private final DynamoDbEnhancedClient dynamoDbEnhancedClient;

    public DynamoDbConfig(DynamoDbEnhancedClient dynamoDbEnhancedClient) {
        this.dynamoDbEnhancedClient = dynamoDbEnhancedClient;
    }

    @PostConstruct // Run this method as soon as the app starts
    public void createTable() {
        System.out.println("------------------------------------------------");
        System.out.println("Attempting to create 'Product' table in DynamoDB...");
        try {
            dynamoDbEnhancedClient.table("Product", TableSchema.fromBean(Product.class)).createTable();
            System.out.println("SUCCESS: 'Product' table created successfully!");
        } catch (Exception e) {
            // I CHANGED THIS LINE TO PRINT THE REAL ERROR:
            System.err.println("CRITICAL ERROR: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("------------------------------------------------");
    }
}