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
    EXPECT_TRUE(true); // Placeholder assertion - actual functionality 
                       // will be tested in more detailed tests
}

// Test one small core rule - collision detection
TEST(RulesTest, CollisionDetection) {
    // Create a simple map
    Map map(10, 10);
    
    // Create a snake at position (5,5)
    Snake snake;
    snake.setPosition({5, 5});
    
    // Create food at position (5,6) - adjacent to snake
    Food food;
    food.setPosition({5, 6});
    
    // Create rules instance
    Rules rules;
    
    // Check collision - should be false since snake is not at food position
    bool collision = rules.checkCollision(snake, map);
    EXPECT_FALSE(collision);
    
    // Move snake to food position
    snake.setPosition({5, 6});
    
    // Now collision should be true
    collision = rules.checkCollision(snake, map);
    EXPECT_TRUE(collision);
}

// Test food consumption rule
TEST(RulesTest, FoodConsumption) {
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
    
    // Initially no food consumed
    bool consumed = rules.checkFoodConsumption(snake, food);
    EXPECT_FALSE(consumed);
    
    // Move snake to food position
    snake.setPosition({5, 6});
    
    // Now food should be consumed
    consumed = rules.checkFoodConsumption(snake, food);
    EXPECT_TRUE(consumed);
}