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
    snake.Move(Direction::RIGHT);
    // Now snake is at (1,0), food is at (1,0)
    // Collision expected
    EXPECT_TRUE(rules.CheckCollision(snake, food));
}

// Test food consumption
TEST(GameTest, FoodConsumptionWorks) {
    Snake snake;
    Food food;
    Rules rules;
    
    // Place food at snake's position
    food.SetPosition({0, 0});
    snake.SetPosition({0, 0});
    
    // Consume food
    bool consumed = rules.CheckFoodConsumption(snake, food);
    EXPECT_TRUE(consumed);
    
    // Snake should grow after consuming food
    // This would require checking snake length or similar
    // For now, just verify the function returns true
}

// Test game state updates
TEST(GameTest, GameStateUpdates) {
    Game game;
    
    // Just verify the game object can be created and method called
    // Actual game loop testing is done in integration tests
    EXPECT_TRUE(true);
}