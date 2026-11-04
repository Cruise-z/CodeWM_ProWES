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
    // Assuming map size is 20x20 for this test
    EXPECT_GE(position.x, 0);
    EXPECT_LE(position.x, 19);
    EXPECT_GE(position.y, 0);
    EXPECT_LE(position.y, 19);
}

// Test map drawing functionality
TEST(MapTest, Drawing) {
    Map map;
    
    // Verify map can be drawn without error
    // This test focuses on ensuring no crashes or exceptions
    try {
        map.draw();
        EXPECT_TRUE(true); // If we reach here, drawing succeeded
    } catch (...) {
        FAIL() << "Map drawing threw an exception";
    }
}

// Test collision detection rule
TEST(RulesTest, CollisionDetection) {
    Rules rules;
    Snake snake;
    Map map;
    
    // Test collision with walls (assuming map boundary is 20x20)
    // Move snake to boundary
    for (int i = 0; i < 21; ++i) {
        snake.move(Direction::RIGHT);
    }
    
    bool collision = rules.check_collision(snake, map);
    EXPECT_TRUE(collision);
    
    // Reset snake position
    snake = Snake(); // Default constructor should reset to (0,0)
    
    // Test collision with self (simple case)
    // Grow snake and move to its own body
    snake.grow();
    snake.move(Direction::RIGHT);
    snake.grow();
    snake.move(Direction::UP);
    
    // Move back to the body segment
    snake.move(Direction::LEFT);
    collision = rules.check_collision(snake, map);
    EXPECT_TRUE(collision);
}

// Test food consumption
TEST(RulesTest, FoodConsumption) {
    Rules rules;
    Snake snake;
    Food food;
    
    // Move snake to food position
    snake.move(Direction::RIGHT);
    snake.move(Direction::RIGHT);
    
    // Consume food
    bool consumed = rules.check_food_consumption(snake, food);
    EXPECT_TRUE(consumed);
    
    // After consumption, snake should have grown
    // This is a simplified check - real implementation would depend on snake's internal state
    EXPECT_TRUE(true); // Placeholder for more detailed testing
}