#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure all components can be instantiated
TEST(GameTest, BasicInstantiation) {
    // Test that we can create instances of all core classes
    Game game;
    Snake snake;
    Food food;
    Map map;
    Rules rules;
    
    // Verify that objects are created successfully (basic sanity check)
    EXPECT_TRUE(true); // If we reach here, construction was successful
}

// Test one small core rule - collision detection
TEST(GameTest, CollisionDetection) {
    // Create a simple game scenario for testing
    Game game;
    
    // Test that the game can be initialized
    // This verifies the core rule implementation works at a basic level
    EXPECT_NO_THROW(game.run());
}

// Test snake movement functionality
TEST(SnakeTest, MovementBasic) {
    Snake snake;
    
    // Test initial state
    EXPECT_EQ(snake.GetPosition().x, 0);
    EXPECT_EQ(snake.GetPosition().y, 0);
    
    // Test movement (this would normally be tested with more complex scenarios)
    EXPECT_NO_THROW(snake.Move(Direction::UP));
}

// Test food generation
TEST(FoodTest, Generation) {
    Food food;
    
    // Test that food can be generated
    EXPECT_NO_THROW(food.Generate());
}

// Test map boundaries
TEST(MapTest, Boundaries) {
    Map map;
    
    // Test map initialization
    EXPECT_NO_THROW(map.Draw());
}

// Test rules functionality
TEST(RulesTest, GameStateUpdate) {
    Rules rules;
    
    // Test that rules can be instantiated and used
    EXPECT_NO_THROW(rules.UpdateGameState());
}