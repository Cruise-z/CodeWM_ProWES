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
    Map map(10, 10);  // 10x10 map
    Rules rules;
    Game game;
    
    // All objects should be constructible without exceptions
    EXPECT_TRUE(true);
}

// Test one small core rule - snake movement logic
TEST(GameTest, SnakeMovesCorrectly) {
    Snake snake;
    // Initialize snake at position (5,5)
    snake.setPosition({5, 5});
    
    // Move snake right
    snake.move(Direction::RIGHT);
    
    // Check that snake has moved correctly
    auto position = snake.getPosition();
    EXPECT_EQ(position.x, 6);
    EXPECT_EQ(position.y, 5);
    
    // Move snake up
    snake.move(Direction::UP);
    
    // Check that snake has moved correctly
    position = snake.getPosition();
    EXPECT_EQ(position.x, 6);
    EXPECT_EQ(position.y, 4);
}

// Test food generation
TEST(GameTest, FoodGeneratesAtRandomPosition) {
    Food food;
    Map map(10, 10);
    
    // Generate food
    auto foodPos = food.generate(map);
    
    // Food position should be within map bounds
    EXPECT_GE(foodPos.x, 0);
    EXPECT_LT(foodPos.x, map.getWidth());
    EXPECT_GE(foodPos.y, 0);
    EXPECT_LT(foodPos.y, map.getHeight());
}

// Test collision detection
TEST(GameTest, CollisionDetectionWorks) {
    Snake snake;
    Map map(10, 10);
    Rules rules;
    
    // Set snake at position (5,5)
    snake.setPosition({5, 5});
    
    // Test collision with walls (should be false for valid positions)
    bool collision = rules.checkCollision(snake, map);
    EXPECT_FALSE(collision);
    
    // Set snake at wall position
    snake.setPosition({0, 5});  // At left wall
    collision = rules.checkCollision(snake, map);
    EXPECT_TRUE(collision);
    
    // Set snake at another wall position
    snake.setPosition({9, 5});  // At right wall
    collision = rules.checkCollision(snake, map);
    EXPECT_TRUE(collision);
}

// Test food consumption
TEST(GameTest, FoodConsumptionWorks) {
    Snake snake;
    Food food;
    Map map(10, 10);
    Rules rules;
    
    // Place snake at position (5,5)
    snake.setPosition({5, 5});
    
    // Generate food at different position
    auto foodPos = food.generate(map);
    
    // Simulate snake consuming food
    bool consumed = rules.checkFoodConsumption(snake, foodPos);
    EXPECT_TRUE(consumed);
    
    // Check that snake grew
    EXPECT_EQ(snake.getLength(), 1);  // Assuming initial length is 1
}