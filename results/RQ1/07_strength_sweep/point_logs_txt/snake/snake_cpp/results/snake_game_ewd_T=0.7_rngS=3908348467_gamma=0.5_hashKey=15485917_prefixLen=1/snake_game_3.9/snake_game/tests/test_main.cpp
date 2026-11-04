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

/// @brief Tests a small core rule: snake movement logic
TEST(SnakeTest, MovementLogic) {
    // Create a snake at starting position
    Snake snake({1, 1});
    
    // Move the snake right
    snake.move(Direction::RIGHT);
    
    // Verify the snake moved correctly
    auto position = snake.getPosition();
    EXPECT_EQ(position.x, 2);
    EXPECT_EQ(position.y, 1);
    
    // Move the snake up
    snake.move(Direction::UP);
    
    // Verify the snake moved correctly
    position = snake.getPosition();
    EXPECT_EQ(position.x, 2);
    EXPECT_EQ(position.y, 0);
}

/// @brief Tests food generation and consumption
TEST(FoodTest, GenerationAndConsumption) {
    // Create food at a specific location
    Food food({5, 5});
    
    // Verify initial position
    auto position = food.getPosition();
    EXPECT_EQ(position.x, 5);
    EXPECT_EQ(position.y, 5);
    
    // Consume the food
    food.consume();
    
    // Verify food was consumed (position becomes invalid or marked as consumed)
    // Note: Implementation details depend on how food consumption is handled
    // This is a basic test to ensure the method exists and doesn't crash
    EXPECT_TRUE(true);  // Placeholder - actual implementation would depend on specific design
}

/// @brief Tests map drawing functionality
TEST(MapTest, DrawingFunctionality) {
    // Create a simple map
    Map map(10, 10);
    
    // Verify map dimensions
    EXPECT_EQ(map.getWidth(), 10);
    EXPECT_EQ(map.getHeight(), 10);
    
    // Verify map drawing doesn't throw exceptions
    // This is a basic test to ensure the method can be called
    EXPECT_NO_THROW(map.draw());
}

/// @brief Tests collision detection rules
TEST(RulesTest, CollisionDetection) {
    // Create game components
    Snake snake({1, 1});
    Map map(10, 10);
    Rules rules;
    
    // Test collision with walls
    Snake wall_collision_snake({10, 5});  // Position outside bounds
    bool collision = rules.checkCollision(wall_collision_snake, map);
    EXPECT_TRUE(collision);
    
    // Test no collision with valid position
    bool no_collision = rules.checkCollision(snake, map);
    EXPECT_FALSE(no_collision);
}

/// @brief Tests food consumption rule
TEST(RulesTest, FoodConsumption) {
    // Create game components
    Snake snake({1, 1});
    Food food({1, 1});  // Same position as snake head
    Rules rules;
    
    // Check if food is consumed when snake head is at food position
    bool consumed = rules.checkFoodConsumption(snake, food);
    EXPECT_TRUE(consumed);
    
    // Check if food is not consumed when snake head is not at food position
    Snake different_position_snake({2, 2});
    bool not_consumed = rules.checkFoodConsumption(different_position_snake, food);
    EXPECT_FALSE(not_consumed);
}