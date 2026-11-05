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
    
    // Just checking that objects can be created without throwing exceptions
    EXPECT_TRUE(true);
}

// Test one small core rule - snake movement
TEST(GameTest, SnakeMovesCorrectly) {
    Snake snake;
    
    // Initial position
    auto initial_position = snake.GetPosition();
    EXPECT_EQ(initial_position.x, 0);
    EXPECT_EQ(initial_position.y, 0);
    
    // Move snake right
    snake.Move(Direction::RIGHT);
    auto new_position = snake.GetPosition();
    EXPECT_EQ(new_position.x, 1);
    EXPECT_EQ(new_position.y, 0);
    
    // Move snake up
    snake.Move(Direction::UP);
    new_position = snake.GetPosition();
    EXPECT_EQ(new_position.x, 1);
    EXPECT_EQ(new_position.y, -1);
}

// Test food generation
TEST(GameTest, FoodGeneratesCorrectly) {
    Food food;
    
    // Generate food at a specific position
    Position pos{5, 5};
    food.Generate(pos);
    
    // Check that food was generated at correct position
    auto food_pos = food.GetPosition();
    EXPECT_EQ(food_pos.x, 5);
    EXPECT_EQ(food_pos.y, 5);
}

// Test map boundaries
TEST(GameTest, MapHasCorrectBoundaries) {
    Map map;
    
    // Check map dimensions
    auto bounds = map.GetBounds();
    EXPECT_EQ(bounds.width, 20);
    EXPECT_EQ(bounds.height, 20);
}

// Test collision detection
TEST(GameTest, CollisionDetectionWorks) {
    Rules rules;
    Snake snake;
    Map map;
    
    // Place snake at origin
    snake.SetPosition({0, 0});
    
    // Check no collision with walls (within bounds)
    bool collision = rules.CheckCollision(snake, map);
    EXPECT_FALSE(collision);
    
    // Place snake at wall boundary
    snake.SetPosition({map.GetBounds().width/2, map.GetBounds().height/2});
    collision = rules.CheckCollision(snake, map);
    EXPECT_FALSE(collision); // Should be false since we're within bounds
    
    // Place snake outside bounds
    snake.SetPosition({-1, 0});
    collision = rules.CheckCollision(snake, map);
    EXPECT_TRUE(collision); // Should be true when outside bounds
}