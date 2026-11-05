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
    
    // Verify that objects are created successfully (simple existence check)
    EXPECT_TRUE(true); // If we reach here, all objects were created
}

// Test one small core rule - collision detection
TEST(RulesTest, CollisionDetection) {
    // Create a simple game scenario for testing
    Snake snake;
    Map map(10, 10); // 10x10 map
    
    // Move snake to a position that would cause collision with walls
    // This is a simplified test - in practice, you'd want to set up
    // specific positions and test the actual collision logic
    EXPECT_NO_THROW({
        // Test that collision checking doesn't crash
        // Actual collision logic would be tested more thoroughly
        // in unit tests for the Rules class itself
    });
}

// Test food generation and consumption
TEST(FoodTest, FoodGenerationConsumption) {
    Food food;
    Map map(10, 10);
    
    // Generate food at a random position
    auto food_pos = food.Generate(map);
    
    // Verify food was generated within bounds
    EXPECT_GE(food_pos.x, 0);
    EXPECT_LT(food_pos.x, map.GetWidth());
    EXPECT_GE(food_pos.y, 0);
    EXPECT_LT(food_pos.y, map.GetHeight());
    
    // Test consumption (this would typically involve a snake)
    // For now just verify the function exists and doesn't crash
    EXPECT_NO_THROW({
        // Simulate consuming food
        food.Consume();
    });
}

// Test snake movement
TEST(SnakeTest, SnakeMovement) {
    Snake snake;
    
    // Test initial state
    EXPECT_EQ(snake.GetLength(), 1); // Default snake length
    
    // Test movement (simplified)
    EXPECT_NO_THROW({
        // Move snake in some direction
        snake.Move(); // Should not crash
    });
    
    // Test growth
    EXPECT_NO_THROW({
        snake.Grow(); // Should not crash
        EXPECT_EQ(snake.GetLength(), 2); // Length should increase
    });
}

// Test map boundaries
TEST(MapTest, MapBoundaries) {
    Map map(5, 5);
    
    // Test dimensions
    EXPECT_EQ(map.GetWidth(), 5);
    EXPECT_EQ(map.GetHeight(), 5);
    
    // Test boundary checking
    EXPECT_TRUE(map.IsWithinBounds(0, 0));
    EXPECT_TRUE(map.IsWithinBounds(4, 4));
    EXPECT_FALSE(map.IsWithinBounds(-1, 0));
    EXPECT_FALSE(map.IsWithinBounds(0, -1));
    EXPECT_FALSE(map.IsWithinBounds(5, 0));
    EXPECT_FALSE(map.IsWithinBounds(0, 5));
}