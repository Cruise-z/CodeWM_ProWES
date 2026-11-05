#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring
TEST(GameTest, GameInitialization) {
    Game game;
    // Verify that game can be constructed without throwing exceptions
    EXPECT_TRUE(true); // Placeholder test - actual implementation would depend on Game's internal state
}

// Test one small core rule
TEST(RulesTest, CollisionDetection) {
    // Create a simple map
    Map map(10, 10);
    
    // Create a snake at position (5,5)
    Snake snake;
    snake.setPosition({5, 5});
    
    // Create food at position (5,6)
    Food food;
    food.setPosition({5, 6});
    
    // Create rules instance
    Rules rules;
    
    // Check collision - should be false since snake and food are at different positions
    bool collision = rules.checkCollision(snake, map);
    EXPECT_FALSE(collision);
    
    // Check food consumption - should be false since snake hasn't moved to food position
    bool consumed = rules.checkFoodConsumption(snake, food);
    EXPECT_FALSE(consumed);
    
    // Move snake to food position
    snake.move(Direction::UP);
    
    // Now check food consumption - should be true
    consumed = rules.checkFoodConsumption(snake, food);
    EXPECT_TRUE(consumed);
}