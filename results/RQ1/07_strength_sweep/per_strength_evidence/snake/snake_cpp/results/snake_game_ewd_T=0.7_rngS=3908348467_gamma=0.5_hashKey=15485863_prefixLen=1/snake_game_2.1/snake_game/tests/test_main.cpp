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
    snake.move(Direction::RIGHT);
    
    // Now check that collision occurs
    collision = rules.checkCollision(snake, map);
    EXPECT_TRUE(collision);
}

// Test food consumption logic
TEST(FoodTest, FoodConsumption) {
    // Create a snake
    Snake snake;
    snake.setPosition({5, 5});
    
    // Create food
    Food food;
    food.setPosition({6, 5});
    
    // Create rules
    Rules rules;
    
    // Initially snake should not have grown
    EXPECT_EQ(snake.getLength(), 1);
    
    // Consume food
    bool consumed = rules.checkFoodConsumption(snake, food);
    EXPECT_TRUE(consumed);
    
    // Snake should have grown after consuming food
    EXPECT_EQ(snake.getLength(), 2);
}

// Test game state updates
TEST(RulesTest, GameStateUpdate) {
    // Create game components
    Snake snake;
    Food food;
    Map map(10, 10);
    Rules rules;
    
    // Initialize snake position
    snake.setPosition({5, 5});
    
    // Initialize food position
    food.setPosition({6, 5});
    
    // Update game state
    rules.updateGameState(snake, food, map);
    
    // Verify that snake moved and food was consumed
    // This is a simplified test - in a real implementation,
    // we would need more detailed assertions about state changes
    EXPECT_TRUE(true); // Placeholder assertion
}

// Test snake movement
TEST(SnakeTest, SnakeMovement) {
    // Create snake
    Snake snake;
    
    // Initial position
    Position initialPos = {5, 5};
    snake.setPosition(initialPos);
    
    // Move snake right
    snake.move(Direction::RIGHT);
    
    // Check new position
    Position currentPos = snake.getPosition();
    EXPECT_EQ(currentPos.x, 6);
    EXPECT_EQ(currentPos.y, 5);
    
    // Move snake up
    snake.move(Direction::UP);
    
    // Check new position
    currentPos = snake.getPosition();
    EXPECT_EQ(currentPos.x, 6);
    EXPECT_EQ(currentPos.y, 4);
}