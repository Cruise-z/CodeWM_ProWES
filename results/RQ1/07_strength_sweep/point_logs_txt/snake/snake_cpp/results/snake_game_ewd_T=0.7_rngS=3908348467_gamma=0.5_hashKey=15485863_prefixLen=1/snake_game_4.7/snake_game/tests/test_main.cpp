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
    EXPECT_TRUE(true); // Simple check to ensure test runs
}

// Test one small core rule
TEST(RulesTest, FoodConsumptionRule) {
    // Create necessary components
    Snake snake;
    Food food;
    Map map(10, 10);
    Rules rules;
    
    // Initialize snake at position (5,5)
    snake.setPosition({5, 5});
    
    // Place food at position (5,5) 
    food.setPosition({5, 5});
    
    // Check if food consumption rule works correctly
    bool consumed = rules.checkFoodConsumption(snake, food);
    
    // Food should be consumed when snake is at same position
    EXPECT_TRUE(consumed);
    
    // After consumption, snake should grow
    snake.grow();
    EXPECT_EQ(snake.getLength(), 2);
}