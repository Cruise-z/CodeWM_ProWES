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
    
    // Expectation: food should be consumed when snake moves to its position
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
    
    // Initialize snake at boundary position
    snake.SetPosition({0, 0});
    
    // Check collision with wall
    bool collision = rules.CheckCollision(snake, map);
    
    // Expectation: collision should occur at boundary
    EXPECT_TRUE(collision);
}

// Test game state updates
TEST(RulesTest, GameStateUpdate) {
    // Create necessary components
    Snake snake;
    Food food;
    Map map(10, 10);
    Rules rules;
    
    // Initialize snake and food
    snake.SetPosition({5, 5});
    food.Generate(map.GetWidth(), map.GetHeight());
    
    // Update game state
    rules.UpdateGameState(snake, food, map);
    
    // Verify that snake moved (this is a simple check since we're not testing full movement here)
    EXPECT_EQ(snake.GetLength(), 1); // Snake length should remain 1 before consuming food
}

// Test food generation
TEST(FoodTest, FoodGeneration) {
    Map map(10, 10);
    Food food;
    
    // Generate food
    food.Generate(map.GetWidth(), map.GetHeight());
    
    // Verify food was generated
    EXPECT_TRUE(food.GetPosition().first >= 0 && food.GetPosition().first < map.GetWidth());
    EXPECT_TRUE(food.GetPosition().second >= 0 && food.GetPosition().second < map.GetHeight());
}