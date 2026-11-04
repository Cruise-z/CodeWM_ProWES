#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, BasicRuntimeWiring) {
    Game game;
    // Just ensure the object can be created and method can be called
    // Actual implementation will depend on Game::run() behavior
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - check if snake grows when it consumes food
TEST(SnakeTest, GrowthOnFoodConsumption) {
    Snake snake;
    Food food;
    
    // Initialize snake at position (5, 5)
    snake.setPosition(5, 5);
    
    // Generate food at position (5, 6) - adjacent to snake
    food.generate(10, 10); // Map size 10x10
    
    // Simulate food consumption
    snake.grow();
    
    // Check if snake length increased
    EXPECT_EQ(snake.getLength(), 2);
}

// Test game map boundaries
TEST(MapTest, BoundaryCheck) {
    Map map(10, 10); // 10x10 map
    
    // Test valid positions
    EXPECT_TRUE(map.isValidPosition(5, 5));
    EXPECT_TRUE(map.isValidPosition(0, 0));
    EXPECT_TRUE(map.isValidPosition(9, 9));
    
    // Test invalid positions
    EXPECT_FALSE(map.isValidPosition(-1, 5));
    EXPECT_FALSE(map.isValidPosition(5, -1));
    EXPECT_FALSE(map.isValidPosition(10, 5));
    EXPECT_FALSE(map.isValidPosition(5, 10));
}

// Test collision detection
TEST(RulesTest, CollisionDetection) {
    Rules rules;
    Snake snake;
    Map map(10, 10);
    
    // Place snake at position (5, 5)
    snake.setPosition(5, 5);
    
    // Test collision with wall
    EXPECT_TRUE(rules.checkCollision(snake, map, 0, 0)); // Should collide with wall
    
    // Test no collision with valid position
    EXPECT_FALSE(rules.checkCollision(snake, map, 5, 5)); // Should not collide
}

// Test food generation
TEST(FoodTest, FoodGeneration) {
    Food food;
    Map map(10, 10);
    
    // Generate food
    food.generate(10, 10);
    
    // Check if food position is valid
    EXPECT_TRUE(map.isValidPosition(food.getX(), food.getY()));
}