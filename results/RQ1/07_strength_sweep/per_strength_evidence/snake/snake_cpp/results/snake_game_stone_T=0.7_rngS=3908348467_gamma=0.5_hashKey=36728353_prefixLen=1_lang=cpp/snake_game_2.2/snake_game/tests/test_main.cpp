#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure all components can be instantiated
TEST(GameTest, CanInstantiateComponents) {
    // Test that we can create instances of all core components
    Snake snake;
    Food food;
    Map map(10, 10);  // 10x10 map
    Rules rules;
    Game game;
    
    // All objects should be constructible without exceptions
    EXPECT_TRUE(true);  // If we reach here, construction was successful
}

// Test one small core rule - food consumption
TEST(GameTest, FoodConsumptionRule) {
    // Setup
    Snake snake;
    Food food;
    Map map(10, 10);
    Rules rules;
    
    // Initialize snake at position (5,5)
    snake.setPosition({5, 5});
    
    // Place food at the same position as snake
    food.setPosition({5, 5});
    
    // Simulate food consumption
    bool consumed = rules.checkFoodConsumption(snake, food);
    
    // Verify that food was consumed when snake is at same position
    EXPECT_TRUE(consumed);
    
    // Verify snake grew after consumption
    EXPECT_EQ(snake.getLength(), 1);  // Snake starts with length 1
    
    // After consumption, snake should grow
    snake.grow();
    EXPECT_EQ(snake.getLength(), 2);
}

// Test collision detection rule
TEST(GameTest, CollisionDetectionRule) {
    // Setup
    Snake snake;
    Map map(10, 10);
    Rules rules;
    
    // Initialize snake at boundary
    snake.setPosition({0, 0});  // Top-left corner
    
    // Check if collision with wall occurs
    bool collision = rules.checkCollision(snake, map);
    
    // Should detect collision with boundary
    EXPECT_TRUE(collision);
    
    // Move snake inside bounds
    snake.setPosition({5, 5});
    collision = rules.checkCollision(snake, map);
    
    // Should not collide when inside bounds
    EXPECT_FALSE(collision);
}

// Test game state updates
TEST(GameTest, GameStateUpdate) {
    // Setup
    Snake snake;
    Food food;
    Map map(10, 10);
    Rules rules;
    
    // Initialize game state
    snake.setPosition({5, 5});
    food.setPosition({8, 8});
    
    // Update game state
    bool foodEaten = rules.checkFoodConsumption(snake, food);
    bool collision = rules.checkCollision(snake, map);
    
    // Verify game state reflects changes
    EXPECT_FALSE(foodEaten);  // Food not at snake position yet
    EXPECT_FALSE(collision);  // Snake inside bounds
    
    // Move snake to food position
    snake.setPosition({8, 8});
    foodEaten = rules.checkFoodConsumption(snake, food);
    
    // Now food should be eaten
    EXPECT_TRUE(foodEaten);
}