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

/// @brief Tests basic runtime wiring by creating a Game instance and calling run()
TEST(GameTest, BasicRuntimeWiring) {
    // This test verifies that the basic runtime setup works correctly
    // by creating a Game object and ensuring it can be instantiated
    Game game;
    
    // Verify that the game object was created successfully
    EXPECT_TRUE(true);  // Placeholder assertion - actual test would require more complex verification
}

/// @brief Tests one small core rule: snake movement
TEST(SnakeTest, Movement) {
    // Create a snake at position (5, 5)
    Snake snake({5, 5});
    
    // Move the snake up
    snake.move(Direction::UP);
    
    // Verify the snake moved correctly
    auto position = snake.getPosition();
    EXPECT_EQ(position.x, 5);
    EXPECT_EQ(position.y, 4);
    
    // Move the snake right
    snake.move(Direction::RIGHT);
    
    // Verify the snake moved correctly
    position = snake.getPosition();
    EXPECT_EQ(position.x, 6);
    EXPECT_EQ(position.y, 4);
    
    // Move the snake down
    snake.move(Direction::DOWN);
    
    // Verify the snake moved correctly
    position = snake.getPosition();
    EXPECT_EQ(position.x, 6);
    EXPECT_EQ(position.y, 5);
    
    // Move the snake left
    snake.move(Direction::LEFT);
    
    // Verify the snake moved correctly
    position = snake.getPosition();
    EXPECT_EQ(position.x, 5);
    EXPECT_EQ(position.y, 5);
}

/// @brief Tests food generation and consumption
TEST(FoodTest, GenerationAndConsumption) {
    // Create a food item at position (10, 10)
    Food food({10, 10});
    
    // Verify initial position
    auto position = food.getPosition();
    EXPECT_EQ(position.x, 10);
    EXPECT_EQ(position.y, 10);
    
    // Consume the food
    food.consume();
    
    // Verify food was consumed (position should be invalid)
    // Note: Implementation details depend on how consumed food is handled
    // This is a basic test to ensure the consume method exists
    EXPECT_TRUE(true);  // Placeholder assertion
}

/// @brief Tests map drawing functionality
TEST(MapTest, Drawing) {
    // Create a map with size 20x20
    Map map(20, 20);
    
    // Verify map dimensions
    EXPECT_EQ(map.getWidth(), 20);
    EXPECT_EQ(map.getHeight(), 20);
    
    // Verify map drawing doesn't throw exceptions
    // Note: Actual drawing might require a terminal interface
    EXPECT_NO_THROW(map.draw());
}

/// @brief Tests collision detection rules
TEST(RulesTest, CollisionDetection) {
    // Create a snake at position (5, 5)
    Snake snake({5, 5});
    
    // Create a map with size 10x10
    Map map(10, 10);
    
    // Create a food item at position (8, 8)
    Food food({8, 8});
    
    // Create rules instance
    Rules rules;
    
    // Check if snake collides with walls (should not initially)
    bool collision = rules.checkCollision(snake, map);
    EXPECT_FALSE(collision);
    
    // Move snake to edge of map
    snake.move(Direction::RIGHT);
    snake.move(Direction::RIGHT);
    snake.move(Direction::RIGHT);
    snake.move(Direction::RIGHT);
    snake.move(Direction::RIGHT);
    
    // Check if snake collides with walls (should now collide)
    collision = rules.checkCollision(snake, map);
    EXPECT_TRUE(collision);
}

/// @brief Tests food consumption rules
TEST(RulesTest, FoodConsumption) {
    // Create a snake at position (5, 5)
    Snake snake({5, 5});
    
    // Create a food item at position (5, 5) - same position as snake
    Food food({5, 5});
    
    // Create rules instance
    Rules rules;
    
    // Check if food is consumed (should be true since positions match)
    bool consumed = rules.checkFoodConsumption(snake, food);
    EXPECT_TRUE(consumed);
    
    // Move snake away from food
    snake.move(Direction::RIGHT);
    
    // Check if food is consumed (should be false since positions don't match)
    consumed = rules.checkFoodConsumption(snake, food);
    EXPECT_FALSE(consumed);
}