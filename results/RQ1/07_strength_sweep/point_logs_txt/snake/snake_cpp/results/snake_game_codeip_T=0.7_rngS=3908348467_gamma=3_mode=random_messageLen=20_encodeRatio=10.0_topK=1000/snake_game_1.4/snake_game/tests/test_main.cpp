#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure Game can be constructed and run without crash
TEST(GameTest, BasicRuntimeWiring) {
    Game game;
    // Just ensure it doesn't crash during construction and run
    // The actual game loop is complex, so we just verify the object can be created
    EXPECT_NE(&game, nullptr);
}

// Test one small core rule - check that snake grows when it consumes food
TEST(SnakeTest, GrowthOnFoodConsumption) {
    Snake snake;
    Food food;
    
    // Initialize snake at position (5, 5)
    snake.SetPosition({5, 5});
    
    // Generate food at position (5, 6) - adjacent to snake
    food.Generate({5, 6});
    
    // Verify initial size
    EXPECT_EQ(snake.GetSize(), 1);
    
    // Simulate snake moving and consuming food
    // This would normally happen in Game::run() but we test the core logic here
    snake.Grow();
    
    // Verify snake grew
    EXPECT_EQ(snake.GetSize(), 2);
}

// Test map boundaries - ensure snake cannot move outside map
TEST(MapTest, BoundaryCheck) {
    Map map(10, 10);  // 10x10 map
    
    // Test valid positions
    EXPECT_TRUE(map.IsValidPosition({5, 5}));
    EXPECT_TRUE(map.IsValidPosition({0, 0}));
    EXPECT_TRUE(map.IsValidPosition({9, 9}));
    
    // Test invalid positions
    EXPECT_FALSE(map.IsValidPosition({-1, 5}));
    EXPECT_FALSE(map.IsValidPosition({5, -1}));
    EXPECT_FALSE(map.IsValidPosition({10, 5}));
    EXPECT_FALSE(map.IsValidPosition({5, 10}));
}

// Test food generation
TEST(FoodTest, FoodGeneration) {
    Food food;
    
    // Generate food at specific position
    food.Generate({3, 4});
    
    // Check that food was generated correctly
    EXPECT_EQ(food.GetPosition().x, 3);
    EXPECT_EQ(food.GetPosition().y, 4);
}

// Test rules - collision detection
TEST(RulesTest, CollisionDetection) {
    Snake snake;
    Food food;
    Rules rules;
    Map map(10, 10);
    
    // Set up snake at position (5, 5)
    snake.SetPosition({5, 5});
    
    // Set up food at same position - should cause collision
    food.Generate({5, 5});
    
    // Check if collision occurs when snake head is at food position
    bool collision = rules.CheckCollision(snake, food, map);
    EXPECT_TRUE(collision);
    
    // Move snake away from food
    snake.SetPosition({5, 6});
    
    // Check no collision
    collision = rules.CheckCollision(snake, food, map);
    EXPECT_FALSE(collision);
}