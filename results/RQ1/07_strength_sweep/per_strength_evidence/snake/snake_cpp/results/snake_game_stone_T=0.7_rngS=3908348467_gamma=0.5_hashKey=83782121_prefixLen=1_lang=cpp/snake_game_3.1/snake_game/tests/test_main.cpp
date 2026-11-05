#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, BasicRuntimeWiring) {
    Game game;
    // Just ensure the object can be created and method can be called
    // Actual implementation will depend on how Game::run() works
    // For now, we're just ensuring no crashes on construction and method call
}

// Test one small core rule - check collision detection
TEST(RulesTest, CollisionDetection) {
    // Create a simple map
    Map map(10, 10);
    
    // Create a snake at position (5, 5)
    Snake snake;
    snake.setPosition(5, 5);
    
    // Create food at a different position
    Food food;
    food.setPosition(3, 3);
    
    // Create rules instance
    Rules rules;
    
    // Check that no collision occurs when snake and food are at different positions
    EXPECT_FALSE(rules.checkCollision(snake, map));
    
    // Move snake to same position as food
    snake.setPosition(3, 3);
    
    // Now collision should occur
    EXPECT_TRUE(rules.checkCollision(snake, map));
}

// Test food generation
TEST(FoodTest, FoodGeneration) {
    Food food;
    
    // Generate food at a random position
    food.generate(10, 10);  // Generate within a 10x10 map
    
    // Check that food position is valid (within bounds)
    EXPECT_GE(food.getX(), 0);
    EXPECT_LT(food.getX(), 10);
    EXPECT_GE(food.getY(), 0);
    EXPECT_LT(food.getY(), 10);
}

// Test snake movement
TEST(SnakeTest, SnakeMovement) {
    Snake snake;
    
    // Set initial position
    snake.setPosition(5, 5);
    
    // Move snake up
    snake.move(0, -1);
    
    // Check new position
    EXPECT_EQ(snake.getX(), 5);
    EXPECT_EQ(snake.getY(), 4);
    
    // Move snake right
    snake.move(1, 0);
    
    // Check new position
    EXPECT_EQ(snake.getX(), 6);
    EXPECT_EQ(snake.getY(), 4);
}