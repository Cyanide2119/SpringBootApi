package com.example.myapi.repository;

import com.example.myapi.model.Product;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.Key;

@Repository
public class ProductRepository {
    // We use the Client directly so we can be precise
    private final DynamoDbEnhancedClient enhancedClient;

    public ProductRepository(DynamoDbEnhancedClient enhancedClient) {
        this.enhancedClient = enhancedClient;
    }

    // Helper method to get the table with the CORRECT name
    private software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable<Product> getTable() {
        // FORCE the name "Product" (Capital P)
        return enhancedClient.table("Product", TableSchema.fromBean(Product.class));
    }

    public void save(Product product) {
        getTable().putItem(product);
    }

    public Product get(String id) {
        Key key = Key.builder().partitionValue(id).build();
        return getTable().getItem(key);
    }
}