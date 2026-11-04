#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring
TEST(GameTest, RuntimeWiring) {
    // Ensure we can create a game instance
    Game game;
    
    // Verify that the game has all required components
    // Note: We cannot directly test internal members due to encapsulation,
    // but we can verify the game runs without crashing
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule: snake movement
TEST(SnakeTest, Movement) {
    Snake snake;
    
    // Test initial position
    auto initial_position = snake.GetHeadPosition();
    EXPECT_EQ(initial_position.x, 0);
    EXPECT_EQ(initial_position.y, 0);
    
    // Test movement
    snake.Move(Direction::UP);
    auto new_position = snake.GetHeadPosition();
    EXPECT_EQ(new_position.x, 0);
    EXPECT_EQ(new_position.y, 1);
    
    // Test another movement
    snake.Move(Direction::LEFT);
    new_position = snake.GetHeadPosition();
    EXPECT_EQ(new_position.x, -1);
    EXPECT_EQ(new_position.y, 1);
}

// Test food generation
TEST(FoodTest, Generation) {
    Food food;
    
    // Generate food at a specific position
    Position pos{5, 5};
    food.Generate(pos);
    
    // Verify food position
    auto food_pos = food.GetPosition();
    EXPECT_EQ(food_pos.x, 5);
    EXPECT_EQ(food_pos.y, 5);
}

// Test map boundaries
TEST(MapTest, Boundaries) {
    Map map(10, 10);
    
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

// Test collision detection
TEST(RulesTest, CollisionDetection) {
    Rules rules;
    Snake snake;
    Map map(10, 10);
    
    // Test no collision when snake is far from walls
    snake.Move(Direction::UP);
    bool collision = rules.CheckCollision(snake, map);
    EXPECT_FALSE(collision);
    
    // Test collision when snake hits wall
    snake = Snake(); // Reset snake to origin
    for (int i = 0; i < 15; ++i) {  // Move beyond boundary
        snake.Move(Direction::UP);
    }
    collision = rules.CheckCollision(snake, map);
    EXPECT_TRUE(collision);
}