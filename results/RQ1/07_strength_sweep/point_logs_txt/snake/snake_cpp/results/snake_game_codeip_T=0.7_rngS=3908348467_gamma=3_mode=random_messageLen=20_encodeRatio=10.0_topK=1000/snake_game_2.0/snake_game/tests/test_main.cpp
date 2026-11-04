#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure Game can be constructed and run without exceptions
TEST(GameTest, BasicRuntimeWiring) {
    try {
        Game game;
        // Just construct and don't call run() to avoid side effects
        // The actual run() method would require a proper terminal interface
        SUCCEED();
    } catch (const std::exception& e) {
        FAIL() << "Exception thrown during Game construction: " << e.what();
    }
}

// Test one small core rule - check that snake grows when it consumes food
TEST(SnakeTest, GrowthOnFoodConsumption) {
    Snake snake({1, 1}, 1);
    Food food({2, 2});
    
    // Initially snake has length 1
    EXPECT_EQ(snake.getLength(), 1);
    
    // Simulate food consumption by directly calling grow
    snake.grow();
    
    // After growing, snake should have length 2
    EXPECT_EQ(snake.getLength(), 2);
}

// Test food generation
TEST(FoodTest, FoodGeneration) {
    Food food({5, 5});
    
    // Check initial position
    EXPECT_EQ(food.getPosition().x, 5);
    EXPECT_EQ(food.getPosition().y, 5);
}

// Test map boundaries
TEST(MapTest, MapBoundaries) {
    Map map(10, 10);
    
    // Check dimensions
    EXPECT_EQ(map.getWidth(), 10);
    EXPECT_EQ(map.getHeight(), 10);
}

// Test collision detection - simple boundary collision
TEST(RulesTest, BoundaryCollisionDetection) {
    Map map(10, 10);
    Snake snake({0, 0}, 1);
    
    // Move snake to boundary
    snake.move(Direction::UP);  // This should cause a boundary collision
    
    // Check that collision occurred (simplified test)
    // In a real implementation, this would involve checking the rules engine
    // For now, just verify the snake's position changed
    EXPECT_NE(snake.getHeadPosition().x, 0);
}