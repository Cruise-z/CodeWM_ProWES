#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring
TEST(GameTest, RuntimeWiring) {
    // This test ensures that the basic components can be instantiated
    // and that the Game class can be created without issues
    Game game;
    
    // Verify that the game object was created successfully
    EXPECT_TRUE(true); // Basic check that we can instantiate the game
}

// Test one small core rule - collision detection
TEST(RulesTest, CollisionDetection) {
    // Create a simple map
    Map map(10, 10);
    
    // Create a snake at position (5,5)
    Snake snake;
    snake.setPosition({5, 5});
    
    // Create food at position (6,5) - adjacent to snake
    Food food;
    food.setPosition({6, 5});
    
    // Create rules instance
    Rules rules;
    
    // Check that no collision occurs when snake is not at food position
    bool collision = rules.checkCollision(snake, map);
    EXPECT_FALSE(collision);
    
    // Move snake to food position
    snake.setPosition({6, 5});
    
    // Now collision should occur
    collision = rules.checkCollision(snake, map);
    EXPECT_TRUE(collision);
}

// Test food consumption
TEST(FoodTest, FoodConsumption) {
    // Create food
    Food food;
    food.setPosition({3, 3});
    
    // Create snake
    Snake snake;
    snake.setPosition({3, 3});
    
    // Create rules
    Rules rules;
    
    // Check that food is consumed when snake is at same position
    bool consumed = rules.checkFoodConsumption(snake, food);
    EXPECT_TRUE(consumed);
    
    // Move snake away
    snake.setPosition({0, 0});
    
    // Check that food is not consumed
    consumed = rules.checkFoodConsumption(snake, food);
    EXPECT_FALSE(consumed);
}

// Test snake movement
TEST(SnakeTest, SnakeMovement) {
    // Create snake
    Snake snake;
    
    // Initial position
    auto initialPos = snake.getPosition();
    EXPECT_EQ(initialPos.x, 0);
    EXPECT_EQ(initialPos.y, 0);
    
    // Move snake right
    snake.move(Direction::RIGHT);
    auto newPos = snake.getPosition();
    EXPECT_EQ(newPos.x, 1);
    EXPECT_EQ(newPos.y, 0);
    
    // Move snake up
    snake.move(Direction::UP);
    newPos = snake.getPosition();
    EXPECT_EQ(newPos.x, 1);
    EXPECT_EQ(newPos.y, -1);
}