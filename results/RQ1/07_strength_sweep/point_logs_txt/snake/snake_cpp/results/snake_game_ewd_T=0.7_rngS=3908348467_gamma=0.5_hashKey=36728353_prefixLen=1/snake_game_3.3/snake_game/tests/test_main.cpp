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
    EXPECT_TRUE(true); // Placeholder test
}

// Test one small core rule: snake grows when it eats food
TEST(RulesTest, SnakeGrowsWhenEatsFood) {
    Snake snake;
    Food food;
    Map map(10, 10);
    Rules rules(map);
    
    // Initialize snake at position (5,5)
    snake.setPosition({5, 5});
    
    // Initialize food at position (5,6) - adjacent to snake
    food.setPosition({5, 6});
    
    // Move snake towards food
    snake.move(Direction::UP);
    
    // Check if snake has grown (should have 2 segments now)
    EXPECT_EQ(snake.getSegments().size(), 2);
}