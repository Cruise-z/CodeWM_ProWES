#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, BasicRuntimeWiring) {
    Game game;
    // Just ensure the object can be created and run without throwing exceptions
    // The actual game loop logic is tested in other more specific tests
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - check collision detection functionality
TEST(RulesTest, CollisionDetection) {
    // Create a simple map
    Map map(10, 10);
    
    // Create a snake at position (5, 5)
    Snake snake;
    snake.setPosition(5, 5);
    
    // Create food at a different position
    Food food;
    food.setPosition(3, 3);
    
    // Create rules instance
    Rules rules;
    
    // Check that no collision occurs when snake and food are at different positions
    EXPECT_FALSE(rules.checkCollision(snake, map));
    
    // Move snake to same position as food
    snake.setPosition(3, 3);
    
    // Now collision should occur
    EXPECT_TRUE(rules.checkCollision(snake, map));
    
    // Test boundary collision
    snake.setPosition(-1, 5);  // Out of bounds
    EXPECT_TRUE(rules.checkCollision(snake, map));
    
    snake.setPosition(5, 15);  // Out of bounds
    EXPECT_TRUE(rules.checkCollision(snake, map));
}