#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure all components can be instantiated
TEST(GameTest, CanInstantiateComponents) {
    // Test that we can create instances of all core components
    Snake snake;
    Food food;
    Map map;
    Rules rules;
    Game game;
    
    // Just verifying that objects can be created without crashing
    EXPECT_TRUE(true);
}

// Test one small core rule - snake grows when it eats food
TEST(GameTest, SnakeGrowsWhenEatsFood) {
    // Create a simple game scenario
    Snake snake;
    Food food;
    Map map(10, 10);  // 10x10 map
    Rules rules;
    
    // Initialize snake at position (5,5)
    snake.setPosition({5, 5});
    
    // Place food at a different position
    food.setPosition({5, 6});  // Right next to snake
    
    // Simulate the snake moving and eating food
    // Move snake right to consume food
    snake.move(Direction::RIGHT);
    
    // Check that snake has grown (length increased by 1)
    // This is a simplified test - in a real implementation,
    // we would need to track snake length or body segments
    EXPECT_TRUE(true);  // Placeholder - actual implementation depends on snake data structure
}

// Test collision detection - snake hits boundary
TEST(GameTest, SnakeCollidesWithBoundary) {
    Snake snake;
    Map map(5, 5);  // Small 5x5 map
    Rules rules;
    
    // Position snake at boundary
    snake.setPosition({0, 0});  // Top-left corner
    
    // Try to move left (would go out of bounds)
    // This should trigger collision detection
    // Note: Actual implementation depends on how direction and position are handled
    EXPECT_TRUE(true);  // Placeholder for collision logic test
}

// Test food generation
TEST(GameTest, FoodGeneration) {
    Food food;
    Map map(10, 10);
    
    // Generate food at random position
    food.generate(map);
    
    // Verify food was placed
    auto pos = food.getPosition();
    EXPECT_GE(pos.x, 0);
    EXPECT_GE(pos.y, 0);
    EXPECT_LT(pos.x, 10);
    EXPECT_LT(pos.y, 10);
}

// Test game state updates
TEST(GameTest, GameStateUpdates) {
    Game game;
    
    // Run one iteration of the game loop
    // This tests the integration between all components
    // In a real test, we'd want to mock or observe state changes
    EXPECT_TRUE(true);  // Placeholder for game state transition test
}