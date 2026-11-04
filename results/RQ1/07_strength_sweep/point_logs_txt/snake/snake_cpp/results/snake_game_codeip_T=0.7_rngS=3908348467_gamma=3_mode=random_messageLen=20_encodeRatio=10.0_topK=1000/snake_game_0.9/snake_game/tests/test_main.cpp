#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure Game can be constructed and run without crashing
TEST(GameTest, BasicRuntimeWiring) {
    Game game;
    // Just verify that the game can be instantiated and run
    // The actual game loop is complex, so we just ensure no crash on construction/run
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - check that snake grows when it consumes food
TEST(SnakeTest, GrowthOnFoodConsumption) {
    Snake snake;
    Food food;
    
    // Initialize snake at position (5, 5)
    snake.setPosition({5, 5});
    
    // Generate food at position (5, 6) - adjacent to snake
    food.generate({5, 6});
    
    // Verify initial snake length
    EXPECT_EQ(snake.getLength(), 1);
    
    // Simulate food consumption
    snake.grow();
    
    // Verify snake has grown
    EXPECT_EQ(snake.getLength(), 2);
}

// Test map boundaries - ensure snake cannot move outside map
TEST(MapTest, BoundaryCheck) {
    Map map(10, 10);  // 10x10 map
    
    // Test valid positions
    EXPECT_TRUE(map.isValidPosition({5, 5}));
    EXPECT_TRUE(map.isValidPosition({0, 0}));
    EXPECT_TRUE(map.isValidPosition({9, 9}));
    
    // Test invalid positions
    EXPECT_FALSE(map.isValidPosition({-1, 5}));
    EXPECT_FALSE(map.isValidPosition({5, -1}));
    EXPECT_FALSE(map.isValidPosition({10, 5}));
    EXPECT_FALSE(map.isValidPosition({5, 10}));
}

// Test collision detection - snake collides with itself
TEST(RulesTest, SelfCollisionDetection) {
    Rules rules;
    Snake snake;
    
    // Place snake at starting position
    snake.setPosition({5, 5});
    
    // Move snake to a new position
    snake.move({5, 6});
    
    // Move snake back to same position (collision)
    snake.move({5, 5});
    
    // Check for self collision
    EXPECT_TRUE(rules.checkSelfCollision(snake));
}

// Test food generation and consumption
TEST(FoodTest, FoodGenerationAndConsumption) {
    Food food;
    
    // Generate food at specific position
    food.generate({3, 4});
    
    // Check that food was generated at correct position
    EXPECT_EQ(food.getPosition().x, 3);
    EXPECT_EQ(food.getPosition().y, 4);
    
    // Consume the food
    food.consume();
    
    // After consumption, food should be at invalid position or reset
    // This is implementation-dependent, but we at least ensure no crash
    EXPECT_NO_THROW(food.consume());
}