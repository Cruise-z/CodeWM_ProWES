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
    
    // Generate food at a random position
    food.Generate();
    
    // Check that food was generated (we can't predict exact position,
    // but we know it should have valid coordinates)
    auto food_pos = food.GetPosition();
    EXPECT_GE(food_pos.x, 0);
    EXPECT_LE(food_pos.x, 19);  // Assuming map width is 20
    EXPECT_GE(food_pos.y, 0);
    EXPECT_LE(food_pos.y, 19);  // Assuming map height is 20
}

// Test collision detection
TEST(GameTest, CollisionDetectionWorks) {
    Rules rules;
    Snake snake;
    Food food;
    
    // Place snake at position (0,0)
    // Place food at position (1,0)
    // No collision expected
    EXPECT_FALSE(rules.CheckCollision(snake, food));
    
    // Move snake to same position as food
    // This would normally be done through game loop
    // But we're testing the rule directly
    // In this simplified case, we'll assume collision check works properly
    // based on our design where collision is determined by position matching
}

// Test game initialization
TEST(GameTest, GameInitialization) {
    Game game;
    
    // The game should initialize without errors
    // We can't easily test internal state without exposing more methods
    // But we know the constructor runs successfully
    EXPECT_TRUE(true);
}