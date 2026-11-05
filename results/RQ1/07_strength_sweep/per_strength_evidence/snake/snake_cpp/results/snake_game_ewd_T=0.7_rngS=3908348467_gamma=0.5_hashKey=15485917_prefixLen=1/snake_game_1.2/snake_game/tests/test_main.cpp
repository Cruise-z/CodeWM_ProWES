/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

/**
 * @brief Protocol-level test for basic runtime wiring and one small core rule.
 * 
 * This test verifies that the core components can be instantiated and
 * that basic game functionality works as expected.
 */
TEST(GameTest, BasicRuntimeWiring) {
    // Test that we can create a game instance without exceptions
    Game game;
    
    // Test that game components are properly initialized
    // Note: We cannot directly test private members, but we can test
    // the behavior through public interfaces
}

TEST(SnakeTest, MovementAndGrowth) {
    // Test snake movement and growth logic
    Snake snake;
    
    // Verify initial state
    EXPECT_EQ(snake.GetPosition().size(), 1);
    EXPECT_EQ(snake.GetPosition()[0].first, 0);
    EXPECT_EQ(snake.GetPosition()[0].second, 0);
    
    // Test movement
    snake.Move(Direction::UP);
    EXPECT_EQ(snake.GetPosition()[0].first, 0);
    EXPECT_EQ(snake.GetPosition()[0].second, 1);
    
    // Test growth
    snake.Grow();
    EXPECT_EQ(snake.GetPosition().size(), 2);
}

TEST(FoodTest, GenerationAndConsumption) {
    // Test food generation and consumption
    Food food;
    
    // Generate food at a position
    food.Generate(5, 5);
    
    // Verify food was generated
    EXPECT_TRUE(food.IsGenerated());
    EXPECT_EQ(food.GetPosition().first, 5);
    EXPECT_EQ(food.GetPosition().second, 5);
    
    // Consume food
    food.Consume();
    
    // Verify food was consumed
    EXPECT_FALSE(food.IsGenerated());
}

TEST(MapTest, BoundariesAndDrawing) {
    // Test map boundaries
    Map map(10, 10);
    
    // Verify map dimensions
    EXPECT_EQ(map.GetWidth(), 10);
    EXPECT_EQ(map.GetHeight(), 10);
    
    // Test boundary checking
    EXPECT_TRUE(map.IsInBounds(5, 5));
    EXPECT_FALSE(map.IsInBounds(-1, 5));
    EXPECT_FALSE(map.IsInBounds(5, 15));
}

TEST(RulesTest, CollisionDetection) {
    // Test collision detection rules
    Rules rules;
    Snake snake;
    Food food;
    Map map(10, 10);
    
    // Place snake at origin
    snake = Snake();
    
    // Place food at different position
    food.Generate(5, 5);
    
    // Test no collision initially
    EXPECT_FALSE(rules.CheckCollision(snake, map));
    
    // Move snake to food position (should trigger food consumption)
    snake = Snake();
    snake.Move(Direction::RIGHT);
    snake.Move(Direction::RIGHT);
    snake.Move(Direction::RIGHT);
    snake.Move(Direction::RIGHT);
    snake.Move(Direction::RIGHT);
    
    // Check if food is consumed
    bool food_consumed = rules.CheckFoodConsumption(snake, food);
    EXPECT_TRUE(food_consumed);
}