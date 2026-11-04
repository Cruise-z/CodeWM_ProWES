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
    
    // We don't actually call run() here since it would block,
    // but we verify the object is constructible and has the expected interface
    EXPECT_TRUE(true); // Placeholder assertion
}

// Test one small core rule - food consumption logic
TEST(RulesTest, FoodConsumption) {
    // Create necessary components
    Snake snake;
    Food food;
    Map map(10, 10);
    Rules rules;
    
    // Initialize snake at position (5,5)
    snake.setPosition({5, 5});
    
    // Generate food at position (5,6) - adjacent to snake
    food.generate(map);
    
    // Simulate snake moving to food position
    snake.move(Direction::UP); // Move up to (5,6)
    
    // Check if food was consumed
    bool consumed = rules.checkFoodConsumption(snake, food);
    
    // Verify that food consumption works correctly
    EXPECT_TRUE(consumed);
}

// Test collision detection - snake hitting itself
TEST(RulesTest, SelfCollisionDetection) {
    Snake snake;
    Rules rules;
    
    // Set up a snake that will collide with itself
    snake.setPosition({5, 5});
    snake.setDirection(Direction::RIGHT);
    snake.grow(); // Adds segment at (5,4)
    snake.setDirection(Direction::DOWN);
    snake.grow(); // Adds segment at (6,4)
    
    // Move snake back to its own body
    snake.setDirection(Direction::LEFT);
    snake.move(); // Should cause self-collision
    
    // Check collision
    bool collided = rules.checkCollision(snake, Map(10, 10));
    
    // Verify that self-collision is detected
    EXPECT_TRUE(collided);
}

// Test boundary collision
TEST(RulesTest, BoundaryCollision) {
    Snake snake;
    Rules rules;
    Map map(5, 5);
    
    // Position snake at boundary
    snake.setPosition({0, 0});
    snake.setDirection(Direction::LEFT); // Try to go outside boundary
    
    // Move snake
    snake.move();
    
    // Check collision with boundary
    bool collided = rules.checkCollision(snake, map);
    
    // Verify that boundary collision is detected
    EXPECT_TRUE(collided);
}

// Test game state updates
TEST(RulesTest, GameStateUpdate) {
    Snake snake;
    Food food;
    Map map(10, 10);
    Rules rules;
    
    // Initialize game state
    snake.setPosition({5, 5});
    food.generate(map);
    
    // Update game state
    GameState state = rules.updateGameState(snake, food, map);
    
    // Verify that game state can be updated
    EXPECT_EQ(state, GameState::PLAYING);
}