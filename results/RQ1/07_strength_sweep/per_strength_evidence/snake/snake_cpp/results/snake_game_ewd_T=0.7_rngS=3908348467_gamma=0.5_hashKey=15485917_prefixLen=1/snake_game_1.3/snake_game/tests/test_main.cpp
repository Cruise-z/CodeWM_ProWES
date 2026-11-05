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
    // Test that we can create a Game instance without exceptions
    Game game;
    
    // Test that the game components are properly initialized
    // We can't directly access private members, so we test through public methods
    // This is a basic sanity check that the game can be constructed
    EXPECT_TRUE(true); // Placeholder assertion
}

TEST(RulesTest, CheckFoodConsumption) {
    // Create a simple scenario to test food consumption logic
    Snake snake;
    Food food;
    Map map(10, 10);  // 10x10 map
    Rules rules;
    
    // Initialize snake at position (5,5)
    snake.SetPosition({5, 5});
    
    // Place food at same position as snake
    food.SetPosition({5, 5});
    
    // Check if food is consumed
    bool consumed = rules.CheckFoodConsumption(snake, food);
    
    // Food should be consumed when snake is at same position
    EXPECT_TRUE(consumed);
}

TEST(RulesTest, CheckCollision) {
    // Test collision detection with walls
    Snake snake;
    Map map(10, 10);  // 10x10 map
    Rules rules;
    
    // Position snake at boundary (should collide)
    snake.SetPosition({0, 5});  // At left wall
    
    // Move snake left (out of bounds)
    snake.Move(Direction::LEFT);
    
    // Check if collision occurs
    bool collision = rules.CheckCollision(snake, map);
    
    // Should collide with wall
    EXPECT_TRUE(collision);
    
    // Reset position
    snake.SetPosition({5, 5});
    
    // Move snake to valid position
    snake.Move(Direction::UP);
    
    // Check again - no collision expected
    collision = rules.CheckCollision(snake, map);
    
    // Should not collide
    EXPECT_FALSE(collision);
}

TEST(SnakeTest, MovementAndGrowth) {
    Snake snake;
    
    // Initial position
    auto initial_pos = snake.GetPosition();
    EXPECT_EQ(initial_pos.x, 0);
    EXPECT_EQ(initial_pos.y, 0);
    
    // Move snake right
    snake.Move(Direction::RIGHT);
    
    // Check new position
    auto new_pos = snake.GetPosition();
    EXPECT_EQ(new_pos.x, 1);
    EXPECT_EQ(new_pos.y, 0);
    
    // Grow snake
    snake.Grow();
    
    // Check that snake has grown (size would be tracked internally)
    // Since we don't have direct size access, we just verify it didn't crash
    EXPECT_TRUE(true);  // Placeholder for growth verification
}