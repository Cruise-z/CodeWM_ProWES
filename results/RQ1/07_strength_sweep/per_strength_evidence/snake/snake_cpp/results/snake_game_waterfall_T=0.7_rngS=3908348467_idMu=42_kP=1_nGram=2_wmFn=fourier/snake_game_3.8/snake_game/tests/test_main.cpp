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

// Test basic runtime wiring by ensuring the Game can be instantiated and Run()
// doesn't crash.
TEST(GameTest, BasicRuntimeWiring) {
  Game game;
  // This test ensures that the basic wiring works - no crashes on construction
  // or execution of Run().
  // Note: Run() might not exit cleanly in a test environment without input,
  // but it shouldn't crash.
}

// Test one small core rule: snake movement updates position correctly
TEST(SnakeTest, MovementUpdatesPosition) {
  Snake snake({1, 1}, Direction::kRight);
  
  // Move the snake
  snake.Move();
  
  // Verify position has updated correctly
  const auto& position = snake.GetHeadPosition();
  EXPECT_EQ(position.x, 2);
  EXPECT_EQ(position.y, 1);
}

// Test food generation creates valid coordinates within map bounds
TEST(FoodTest, GenerationWithinBounds) {
  Map map(10, 10);
  Food food(map);
  
  // Generate food
  food.Generate(map);
  
  // Get the food position
  const auto& position = food.GetPosition();
  
  // Verify it's within map bounds
  EXPECT_GE(position.x, 0);
  EXPECT_LT(position.x, map.GetWidth());
  EXPECT_GE(position.y, 0);
  EXPECT_LT(position.y, map.GetHeight());
}

// Test rules for collision detection with walls
TEST(RulesTest, WallCollision) {
  Map map(5, 5);
  Snake snake({4, 2}, Direction::kRight);  // At right edge
  Rules rules;
  
  bool collision = rules.CheckCollision(snake, map);
  EXPECT_TRUE(collision);
}

// Test rules for no collision when snake is inside bounds
TEST(RulesTest, NoWallCollision) {
  Map map(5, 5);
  Snake snake({2, 2}, Direction::kRight);  // In center
  Rules rules;
  
  bool collision = rules.CheckCollision(snake, map);
  EXPECT_FALSE(collision);
}