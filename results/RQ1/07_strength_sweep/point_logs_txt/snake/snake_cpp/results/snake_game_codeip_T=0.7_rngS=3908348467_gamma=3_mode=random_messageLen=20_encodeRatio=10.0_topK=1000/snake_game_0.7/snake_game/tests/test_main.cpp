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
    
    // Set up a snake that will collide with itself
    snake.setPosition({5, 5});
    snake.setDirection(Direction::UP);
    
    // Move snake to create a self-collision scenario
    snake.move();
    snake.move();
    
    // Check if collision occurs
    bool collision = rules.checkCollision(snake, Map(10, 10));
    EXPECT_TRUE(collision);
}

// Test food generation and consumption
TEST(FoodTest, FoodGenerationAndConsumption) {
    Food food;
    Map map(10, 10);
    
    // Generate food
    food.generate({3, 3});
    
    // Verify food exists
    EXPECT_TRUE(food.exists());
    
    // Consume food
    food.consume();
    
    // Verify food no longer exists
    EXPECT_FALSE(food.exists());
}