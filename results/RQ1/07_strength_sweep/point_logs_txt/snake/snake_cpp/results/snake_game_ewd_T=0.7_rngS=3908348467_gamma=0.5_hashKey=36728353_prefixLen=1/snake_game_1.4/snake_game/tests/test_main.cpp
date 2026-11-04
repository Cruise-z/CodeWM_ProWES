#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring
TEST(GameTest, RuntimeWiring) {
    // Ensure we can create a game instance
    Game game;
    
    // Verify that the game can be constructed without throwing exceptions
    EXPECT_NO_THROW(Game());
}

// Test one small core rule - food consumption
TEST(RulesTest, FoodConsumption) {
    // Create necessary components
    Snake snake;
    Food food;
    Map map(10, 10);
    Rules rules;
    
    // Initialize snake at position (5,5)
    snake.setPosition({5, 5});
    
    // Generate food at position (5,6)
    food.generate(map.getWidth(), map.getHeight());
    
    // Simulate food consumption
    bool consumed = rules.checkFoodConsumption(snake, food);
    
    // Verify that food was consumed when snake is at the same position
    EXPECT_TRUE(consumed);
    
    // Verify snake grew after consuming food
    EXPECT_EQ(snake.getLength(), 2); // Assuming initial length is 1
}