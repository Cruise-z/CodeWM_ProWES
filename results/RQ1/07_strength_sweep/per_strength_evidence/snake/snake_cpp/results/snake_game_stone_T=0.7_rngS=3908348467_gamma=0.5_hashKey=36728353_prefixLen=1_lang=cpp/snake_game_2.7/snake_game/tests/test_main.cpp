#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure the Game can be instantiated and run without crashing
TEST(GameTest, InstantiationAndBasicRun) {
    // This test verifies that the Game class can be instantiated
    // and its run method doesn't throw exceptions under normal conditions
    Game game;
    
    // Since run() is a void method and may involve UI or other environment-specific code,
    // we're mainly testing that it doesn't crash during initialization and setup
    // The actual game loop behavior is tested in more detailed unit tests below
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - check collision detection
TEST(RulesTest, CollisionDetection) {
    // Create a simple map
    Map map(10, 10);
    
    // Create a snake at position (5,5)
    Snake snake;
    snake.setPosition({5, 5});
    
    // Create food at a different position
    Food food;
    food.setPosition({3, 3});
    
    // Create rules instance
    Rules rules;
    
    // Test no collision when snake and food are at different positions
    EXPECT_FALSE(rules.checkCollision(snake, map));
    
    // Move snake to food position
    snake.setPosition({3, 3});
    
    // Test collision when snake head is at food position
    EXPECT_TRUE(rules.checkCollision(snake, map));
}

// Test food generation
TEST(FoodTest, FoodGeneration) {
    // Create a map
    Map map(10, 10);
    
    // Create food instance
    Food food;
    
    // Generate food at random position
    food.generate(map);
    
    // Check that food has a valid position within map boundaries
    auto pos = food.getPosition();
    EXPECT_GE(pos.x, 0);
    EXPECT_LT(pos.x, map.getWidth());
    EXPECT_GE(pos.y, 0);
    EXPECT_LT(pos.y, map.getHeight());
}

// Test snake movement
TEST(SnakeTest, SnakeMovement) {
    // Create a snake
    Snake snake;
    
    // Set initial position
    snake.setPosition({5, 5});
    
    // Move snake up
    snake.move(Direction::UP);
    
    // Check new position
    auto pos = snake.getPosition();
    EXPECT_EQ(pos.x, 5);
    EXPECT_EQ(pos.y, 4);
    
    // Move snake right
    snake.move(Direction::RIGHT);
    
    // Check new position
    pos = snake.getPosition();
    EXPECT_EQ(pos.x, 6);
    EXPECT_EQ(pos.y, 4);
}

// Test snake growth
TEST(SnakeTest, SnakeGrowth) {
    // Create a snake
    Snake snake;
    
    // Initially snake length should be 1
    EXPECT_EQ(snake.getLength(), 1);
    
    // Grow snake
    snake.grow();
    
    // After growing, snake length should be 2
    EXPECT_EQ(snake.getLength(), 2);
}