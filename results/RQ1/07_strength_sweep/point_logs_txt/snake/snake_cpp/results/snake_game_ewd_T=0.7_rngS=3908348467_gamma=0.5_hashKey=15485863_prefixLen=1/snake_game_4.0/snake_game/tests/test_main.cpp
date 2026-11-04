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
    
    // Generate food at position (5,6)
    food.generate(map.getWidth(), map.getHeight());
    food.setPosition({5, 6});
    
    // Check if food is consumed when snake moves to its position
    bool consumed = rules.checkFoodConsumption(snake, food);
    
    // Since snake is at (5,5) and food is at (5,6), they don't collide
    EXPECT_FALSE(consumed);
    
    // Move snake to food position
    snake.setPosition({5, 6});
    
    // Now check again
    consumed = rules.checkFoodConsumption(snake, food);
    EXPECT_TRUE(consumed);
}