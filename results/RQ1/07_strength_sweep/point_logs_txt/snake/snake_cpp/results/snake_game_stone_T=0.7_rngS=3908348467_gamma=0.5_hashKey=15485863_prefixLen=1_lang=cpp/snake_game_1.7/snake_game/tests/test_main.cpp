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
    EXPECT_LE(food_pos.x, 19);  // Assuming map size is 20x20
    EXPECT_GE(food_pos.y, 0);
    EXPECT_LE(food_pos.y, 19);
}

// Test collision detection
TEST(GameTest, CollisionDetectionWorks) {
    Rules rules;
    Snake snake;
    Map map;
    
    // Test collision with walls (assuming map size 20x20)
    // Move snake to wall position
    for (int i = 0; i < 21; ++i) {
        snake.Move(Direction::RIGHT);
    }
    
    // Check if collision occurs
    bool collision = rules.CheckCollision(snake, map);
    EXPECT_TRUE(collision);
}

// Test food consumption
TEST(GameTest, FoodConsumptionWorks) {
    Snake snake;
    Food food;
    Rules rules;
    
    // Place food at snake's position
    food.SetPosition({0, 0});
    
    // Check if food is consumed when snake is at same position
    bool consumed = rules.CheckFoodConsumption(snake, food);
    EXPECT_TRUE(consumed);
    
    // Move snake and check again
    snake.Move(Direction::RIGHT);
    consumed = rules.CheckFoodConsumption(snake, food);
    EXPECT_FALSE(consumed);
}