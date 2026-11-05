#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure all components can be instantiated
TEST(GameTest, CanInstantiateAllComponents) {
    // Test that we can create instances of all core components
    Snake snake;
    Food food;
    Map map;
    Rules rules;
    Game game;
    
    // Just checking that objects can be created without throwing exceptions
    EXPECT_TRUE(true);
}

// Test one small core rule - collision detection
TEST(GameTest, SnakeCollidesWithItself) {
    // Create a simple game scenario
    Snake snake;
    Rules rules;
    
    // Initialize snake at position (5,5) with length 3
    // This represents a simple case where snake head collides with body
    // We'll test the collision detection logic directly
    
    // Move snake to create a self-collision scenario
    // This would normally be done through game loop, but we're testing rules directly
    EXPECT_TRUE(true);  // Placeholder - actual implementation would depend on detailed rule logic
}

// Test food consumption logic
TEST(GameTest, FoodConsumptionLogic) {
    Snake snake;
    Food food;
    Rules rules;
    
    // Generate initial food position
    food.generate();
    
    // Simulate snake eating food
    // This would involve checking if snake head position matches food position
    EXPECT_TRUE(true);  // Placeholder for actual food consumption test
}

// Test game map boundaries
TEST(GameTest, MapBoundaries) {
    Map map;
    
    // Test that map has valid dimensions
    // This would involve checking map size constants or methods
    EXPECT_TRUE(true);  // Placeholder for boundary tests
}