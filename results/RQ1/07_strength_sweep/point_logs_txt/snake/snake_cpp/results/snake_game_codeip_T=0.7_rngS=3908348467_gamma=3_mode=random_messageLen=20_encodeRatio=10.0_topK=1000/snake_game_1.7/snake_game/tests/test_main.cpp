#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure Game can be constructed and run without crash
TEST(GameTest, ConstructionAndRun) {
    Game game;
    // The test simply verifies that the game can be constructed and run
    // without throwing exceptions or crashing. The actual game loop is
    // not tested here as it would require more complex mocking/setup.
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - food consumption
TEST(RulesTest, FoodConsumption) {
    // Setup
    Snake snake;
    Food food;
    Map map(10, 10);
    Rules rules;
    
    // Initialize snake at position (5,5)
    snake.setPosition({5, 5});
    
    // Place food at position (5,6)
    food.setPosition({5, 6});
    
    // Verify initial state
    EXPECT_EQ(snake.getPosition(), (Position{5, 5}));
    EXPECT_EQ(food.getPosition(), (Position{5, 6}));
    
    // Simulate food consumption
    bool consumed = rules.checkFoodConsumption(snake, food);
    
    // Verify food was consumed
    EXPECT_TRUE(consumed);
    
    // Verify snake grew
    EXPECT_EQ(snake.getLength(), 2); // Assuming initial length is 1
    
    // Verify food was removed
    EXPECT_FALSE(food.isAlive());
}