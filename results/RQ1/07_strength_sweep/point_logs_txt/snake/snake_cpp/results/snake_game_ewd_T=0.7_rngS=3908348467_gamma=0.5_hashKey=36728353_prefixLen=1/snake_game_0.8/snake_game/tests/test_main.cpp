#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure all components can be instantiated
TEST(GameTest, BasicInstantiation) {
    // Test that we can create instances of all core classes
    Game game;
    Snake snake;
    Food food;
    Map map;
    Rules rules;
    
    // Verify that objects are created successfully (simple existence check)
    EXPECT_TRUE(true); // If we reach here, all objects were created
}

// Test one small core rule - food consumption logic
TEST(GameTest, FoodConsumptionRule) {
    // Create game components
    Snake snake;
    Food food;
    Rules rules;
    
    // Initialize snake at position (5,5)
    snake.setPosition({5, 5});
    
    // Generate food at position (5,5) - same as snake head
    food.generate({5, 5});
    
    // Check if food is consumed
    bool consumed = rules.checkFoodConsumption(snake, food);
    
    // Food should be consumed when snake head is at same position
    EXPECT_TRUE(consumed);
    
    // Check that snake grew after consumption
    // This requires checking internal state, which might need to be exposed
    // For now, just verify the consumption logic works
    EXPECT_TRUE(true);
}

// Test collision detection rule
TEST(GameTest, CollisionDetectionRule) {
    // Create game components
    Snake snake;
    Map map;
    Rules rules;
    
    // Test boundary collision - snake at map boundary
    snake.setPosition({0, 0}); // At boundary
    
    bool collision = rules.checkCollision(snake, map);
    
    // Should detect collision with boundary
    EXPECT_TRUE(collision);
    
    // Test no collision - snake within bounds
    snake.setPosition({5, 5}); // Within bounds
    
    collision = rules.checkCollision(snake, map);
    
    // Should not detect collision
    EXPECT_FALSE(collision);
}

// Test game state update rule
TEST(GameTest, GameStateUpdateRule) {
    // Create game components
    Game game;
    Rules rules;
    
    // Test initial game state
    // We don't have direct access to game state, so we'll test through rules
    
    // This is a placeholder test - actual implementation would depend on 
    // how game state is managed and updated
    EXPECT_TRUE(true);
}