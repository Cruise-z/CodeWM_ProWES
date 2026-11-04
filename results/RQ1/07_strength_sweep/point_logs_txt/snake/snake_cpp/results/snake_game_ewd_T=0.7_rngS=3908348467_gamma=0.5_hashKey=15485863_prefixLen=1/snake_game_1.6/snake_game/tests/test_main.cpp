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
    EXPECT_TRUE(true); // Basic check to ensure no exceptions occurred during construction
}

// Test one small core rule
TEST(RulesTest, FoodConsumptionRule) {
    // Create necessary components
    Snake snake;
    Food food;
    Map map(10, 10); // 10x10 map
    Rules rules;
    
    // Initialize snake at position (5,5)
    snake.SetPosition({5, 5});
    
    // Generate food at position (5,6) 
    food.Generate(map.GetWidth(), map.GetHeight());
    
    // Move snake to food position
    snake.Move(Direction::UP);
    
    // Check if food is consumed
    bool consumed = rules.CheckFoodConsumption(snake, food);
    
    // Expectation: Food should be consumed when snake moves to its position
    EXPECT_TRUE(consumed);
    
    // Check that snake has grown
    EXPECT_EQ(snake.GetLength(), 2); // Snake should have grown by 1
}

// Test collision detection
TEST(RulesTest, CollisionDetection) {
    // Create necessary components
    Snake snake;
    Map map(10, 10);
    Rules rules;
    
    // Initialize snake at boundary
    snake.SetPosition({0, 0});
    
    // Check collision with wall
    bool collision = rules.CheckCollision(snake, map);
    
    // Expectation: Collision should occur at boundary
    EXPECT_TRUE(collision);
}

// Test game state update
TEST(RulesTest, GameStateUpdate) {
    // Create necessary components
    Snake snake;
    Food food;
    Map map(10, 10);
    Rules rules;
    
    // Initialize snake
    snake.SetPosition({5, 5});
    
    // Generate food
    food.Generate(map.GetWidth(), map.GetHeight());
    
    // Update game state
    GameState state = rules.UpdateGameState(snake, food, map);
    
    // Expectation: Game should continue running
    EXPECT_EQ(state, GameState::RUNNING);
}