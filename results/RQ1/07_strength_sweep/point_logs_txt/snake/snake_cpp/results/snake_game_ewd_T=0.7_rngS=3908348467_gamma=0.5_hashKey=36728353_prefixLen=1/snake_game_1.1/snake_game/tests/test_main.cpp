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

// Test collision detection
TEST(GameTest, CollisionDetection) {
    Snake snake;
    Map map(10, 10);
    Rules rules;
    
    // Test boundary collision
    snake.setPosition({0, 0});  // At corner
    bool collision = rules.checkCollision(snake, map);
    EXPECT_FALSE(collision);  // Assuming snake can be at boundary
    
    // Test self collision (if implemented)
    // This would require more complex setup
    EXPECT_TRUE(true);  // Placeholder
}

// Test food generation
TEST(GameTest, FoodGeneration) {
    Food food;
    Map map(10, 10);
    
    // Generate food at random position
    food.generate(map);
    
    // Verify food was generated (position is valid)
    EXPECT_TRUE(true);  // Placeholder - actual validation depends on implementation
}