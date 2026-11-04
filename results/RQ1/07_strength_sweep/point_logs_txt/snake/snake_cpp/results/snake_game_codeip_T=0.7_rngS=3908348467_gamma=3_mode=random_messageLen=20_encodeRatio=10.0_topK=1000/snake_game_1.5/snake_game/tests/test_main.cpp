#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure Game can be constructed and run without crash
TEST(GameTest, BasicRuntimeWiring) {
    Game game;
    // Just ensure the object can be created and run without throwing exceptions
    // The actual game loop is not tested here as it would require more complex mocking
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - check that snake grows when it consumes food
TEST(SnakeTest, GrowthOnFoodConsumption) {
    Snake snake;
    Food food;
    
    // Initialize snake at position (5, 5)
    snake.setPosition(5, 5);
    
    // Generate food at position (5, 6) - adjacent to snake
    food.generate(5, 6);
    
    // Store initial length
    int initialLength = snake.getLength();
    
    // Simulate food consumption (this would normally happen in Rules::checkFoodConsumption)
    // We directly test the grow functionality here
    snake.grow();
    
    // Check that snake has grown
    EXPECT_GT(snake.getLength(), initialLength);
}

// Test map boundaries - ensure snake cannot move outside map
TEST(MapTest, BoundaryCheck) {
    Map map(10, 10);  // 10x10 map
    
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

// Test rules collision detection - simple boundary collision
TEST(RulesTest, BoundaryCollisionDetection) {
    Rules rules;
    Map map(10, 10);
    Snake snake;
    
    // Place snake at boundary
    snake.setPosition(0, 5);
    
    // Check if collision occurs at boundary
    bool collision = rules.checkCollision(snake, map);
    EXPECT_TRUE(collision);
    
    // Place snake inside boundary
    snake.setPosition(5, 5);
    
    // Check that no collision occurs
    collision = rules.checkCollision(snake, map);
    EXPECT_FALSE(collision);
}

// Test food generation - ensure food is generated within map bounds
TEST(FoodTest, FoodGenerationBounds) {
    Food food;
    Map map(10, 10);
    
    // Generate food multiple times to check bounds
    for (int i = 0; i < 100; ++i) {
        food.generate(5, 5);  // Seed position (will be ignored in actual implementation)
        Position pos = food.getPosition();
        
        // Check that generated position is within map bounds
        EXPECT_TRUE(map.isValidPosition(pos.x, pos.y));
    }
}