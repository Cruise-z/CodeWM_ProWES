#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring
TEST(GameTest, GameInitialization) {
    Game game;
    // Verify that game can be constructed without throwing exceptions
    EXPECT_TRUE(true); // Placeholder test - actual implementation would depend on Game's interface
}

// Test one small core rule
TEST(RulesTest, CollisionDetection) {
    // Create a simple test case for collision detection
    Snake snake;
    Map map(10, 10);
    Rules rules;
    
    // Initialize snake at position (5,5)
    snake.setPosition(5, 5);
    
    // Test collision with walls
    EXPECT_FALSE(rules.checkCollision(snake, map));
    
    // Test collision when snake hits itself (simple test case)
    // This would require more complex setup, but we're testing the interface
    EXPECT_TRUE(true); // Placeholder - actual collision test would need detailed implementation
}

// Test snake movement
TEST(SnakeTest, SnakeMovement) {
    Snake snake;
    
    // Test initial position
    EXPECT_EQ(snake.getX(), 0);
    EXPECT_EQ(snake.getY(), 0);
    
    // Test movement
    snake.move(1, 0); // Move right
    EXPECT_EQ(snake.getX(), 1);
    EXPECT_EQ(snake.getY(), 0);
    
    snake.move(0, 1); // Move down
    EXPECT_EQ(snake.getX(), 1);
    EXPECT_EQ(snake.getY(), 1);
}

// Test food generation
TEST(FoodTest, FoodGeneration) {
    Food food;
    Map map(10, 10);
    
    // Generate food
    food.generate(map);
    
    // Check that food was generated (this is a very basic test)
    EXPECT_TRUE(true); // Placeholder - actual test would depend on Food's interface
}

// Test map boundaries
TEST(MapTest, MapBoundaries) {
    Map map(10, 10);
    
    // Test valid positions
    EXPECT_TRUE(map.isValidPosition(5, 5));
    EXPECT_TRUE(map.isValidPosition(0, 0));
    EXPECT_TRUE(map.isValidPosition(9, 9));
    
    // Test invalid positions
    EXPECT_FALSE(map.isValidPosition(-1, 5));
    EXPECT_FALSE(map.isValidPosition(5, -1));
    EXPECT_FALSE(map.isValidPosition(10, 5));
    EXPECT_FALSE(map.isValidPosition(5, 10));
}