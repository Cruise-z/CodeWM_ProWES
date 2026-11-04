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
    
    // Just verifying that objects can be created without throwing exceptions
    EXPECT_TRUE(true);
}

// Test one small core rule - snake movement logic
TEST(SnakeTest, MovementLogic) {
    Snake snake;
    
    // Initial position should be at (0, 0)
    EXPECT_EQ(snake.GetHead().x, 0);
    EXPECT_EQ(snake.GetHead().y, 0);
    
    // Move right
    snake.Move(Direction::RIGHT);
    EXPECT_EQ(snake.GetHead().x, 1);
    EXPECT_EQ(snake.GetHead().y, 0);
    
    // Move up
    snake.Move(Direction::UP);
    EXPECT_EQ(snake.GetHead().x, 1);
    EXPECT_EQ(snake.GetHead().y, 1);
    
    // Move left
    snake.Move(Direction::LEFT);
    EXPECT_EQ(snake.GetHead().x, 0);
    EXPECT_EQ(snake.GetHead().y, 1);
    
    // Move down
    snake.Move(Direction::DOWN);
    EXPECT_EQ(snake.GetHead().x, 0);
    EXPECT_EQ(snake.GetHead().y, 0);
}

// Test food generation
TEST(FoodTest, Generation) {
    Food food;
    Position pos = food.Generate();
    
    // Food position should be within valid bounds (assuming map size is 20x20)
    EXPECT_GE(pos.x, 0);
    EXPECT_LE(pos.x, 19);
    EXPECT_GE(pos.y, 0);
    EXPECT_LE(pos.y, 19);
}

// Test map boundaries
TEST(MapTest, Boundaries) {
    Map map;
    
    // Test that positions within bounds are valid
    EXPECT_TRUE(map.IsValidPosition({0, 0}));
    EXPECT_TRUE(map.IsValidPosition({19, 19}));
    EXPECT_TRUE(map.IsValidPosition({10, 10}));
    
    // Test that positions outside bounds are invalid
    EXPECT_FALSE(map.IsValidPosition({-1, 0}));
    EXPECT_FALSE(map.IsValidPosition({0, -1}));
    EXPECT_FALSE(map.IsValidPosition({20, 10}));
    EXPECT_FALSE(map.IsValidPosition({10, 20}));
}

// Test collision detection
TEST(RulesTest, CollisionDetection) {
    Rules rules;
    Snake snake;
    Map map;
    
    // Initially no collision
    EXPECT_FALSE(rules.CheckCollision(snake, map));
    
    // Move snake to edge to potentially cause collision
    snake.Move(Direction::RIGHT);
    snake.Move(Direction::RIGHT);
    snake.Move(Direction::RIGHT);
    snake.Move(Direction::RIGHT);
    snake.Move(Direction::RIGHT);
    
    // Still no collision since we're not hitting walls or self
    EXPECT_FALSE(rules.CheckCollision(snake, map));
}

// Test food consumption
TEST(RulesTest, FoodConsumption) {
    Rules rules;
    Snake snake;
    Food food;
    
    // Generate initial food position
    Position foodPos = food.Generate();
    
    // Initially no consumption
    EXPECT_FALSE(rules.CheckFoodConsumption(snake, foodPos));
    
    // Move snake to food position
    snake.SetHead(foodPos);
    
    // Now should consume food
    EXPECT_TRUE(rules.CheckFoodConsumption(snake, foodPos));
}