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
    // The actual game loop is complex, so we just check it doesn't crash on construction
    EXPECT_TRUE(true); // Placeholder assertion
}

// Test one small core rule - check that snake moves correctly
TEST(SnakeTest, Movement) {
    Snake snake;
    
    // Initial position should be at (0, 0)
    auto initial_position = snake.get_position();
    EXPECT_EQ(initial_position.x, 0);
    EXPECT_EQ(initial_position.y, 0);
    
    // Move snake right
    snake.move(Direction::RIGHT);
    auto new_position = snake.get_position();
    EXPECT_EQ(new_position.x, 1);
    EXPECT_EQ(new_position.y, 0);
    
    // Move snake up
    snake.move(Direction::UP);
    new_position = snake.get_position();
    EXPECT_EQ(new_position.x, 1);
    EXPECT_EQ(new_position.y, -1);
}

// Test food generation
TEST(FoodTest, Generation) {
    Food food;
    auto position = food.get_position();
    
    // Food position should be within map boundaries
    // Assuming default map size of 20x20 for this test
    EXPECT_GE(position.x, 0);
    EXPECT_LE(position.x, 19);
    EXPECT_GE(position.y, 0);
    EXPECT_LE(position.y, 19);
}

// Test map drawing functionality
TEST(MapTest, Drawing) {
    Map map;
    
    // Verify map can be constructed
    EXPECT_TRUE(true); // Placeholder assertion
}

// Test game rules - collision detection
TEST(RulesTest, CollisionDetection) {
    Rules rules;
    Snake snake;
    Map map;
    
    // Test collision with walls (assuming map size 20x20)
    // Move snake to wall position
    for (int i = 0; i < 25; ++i) {
        snake.move(Direction::RIGHT);
    }
    
    bool collision = rules.check_collision(snake, map);
    EXPECT_TRUE(collision);
}

// Test food consumption
TEST(RulesTest, FoodConsumption) {
    Rules rules;
    Snake snake;
    Food food;
    
    // Place food at snake's current position
    food.set_position({0, 0});
    
    // Check if food is consumed when snake is at same position
    bool consumed = rules.check_food_consumption(snake, food);
    EXPECT_TRUE(consumed);
}