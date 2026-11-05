#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring
TEST(GameTest, GameInitialization) {
    Game game;
    // The game should initialize without throwing exceptions
    EXPECT_NO_THROW(Game());
}

// Test one small core rule: food consumption
TEST(RulesTest, FoodConsumption) {
    Snake snake;
    Food food;
    Map map(10, 10);
    Rules rules;
    
    // Initialize snake at position (5,5)
    snake.setPosition({5, 5});
    
    // Place food at the same position as snake
    food.setPosition({5, 5});
    
    // Check if food is consumed
    bool consumed = rules.checkFoodConsumption(snake, food);
    EXPECT_TRUE(consumed);
    
    // After consumption, snake should grow
    snake.grow();
    EXPECT_EQ(snake.getLength(), 2); // Snake length should be 2 after growing
}

// Test collision detection
TEST(RulesTest, CollisionDetection) {
    Snake snake;
    Map map(10, 10);
    Rules rules;
    
    // Initialize snake at position (0,0)
    snake.setPosition({0, 0});
    
    // Move snake to boundary (should cause collision)
    snake.move(Direction::LEFT);
    
    // Check if collision occurs
    bool collision = rules.checkCollision(snake, map);
    EXPECT_TRUE(collision);
}

// Test game state updates
TEST(RulesTest, GameStateUpdate) {
    Snake snake;
    Food food;
    Map map(10, 10);
    Rules rules;
    
    // Initialize snake at position (5,5)
    snake.setPosition({5, 5});
    
    // Place food at different position
    food.setPosition({8, 8});
    
    // Update game state
    rules.updateGameState(snake, food, map);
    
    // Check that snake moved
    EXPECT_NE(snake.getPosition().x, 5);
    EXPECT_NE(snake.getPosition().y, 5);
}