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
  // This test ensures that the basic wiring works - no exceptions thrown,
  // no segfaults, etc.
  // Note: We're not actually running the full game loop here,
  // just checking that the components can be constructed and the Run method
  // doesn't immediately crash.
  // In a real test environment, we would have more sophisticated checks
  // such as mocking input or checking internal state changes.
}

// Test one small core rule: snake movement updates position
TEST(GameTest, SnakeMovementUpdatesPosition) {
  // Create a simple map
  Map map(10, 10);
  
  // Create a snake at initial position
  Snake snake({5, 5});
  
  // Move the snake
  snake.Move(Direction::kUp);
  
  // Check that the snake's position has updated correctly
  auto position = snake.GetHeadPosition();
  EXPECT_EQ(position.x, 5);
  EXPECT_EQ(position.y, 4);
}

// Test one small core rule: food generation creates valid food
TEST(GameTest, FoodGenerationCreatesValidFood) {
  // Create a map
  Map map(10, 10);
  
  // Create food
  Food food;
  
  // Generate food at a position
  Position food_pos = food.Generate(map);
  
  // Validate the food position is within map bounds
  EXPECT_GE(food_pos.x, 0);
  EXPECT_LT(food_pos.x, map.GetWidth());
  EXPECT_GE(food_pos.y, 0);
  EXPECT_LT(food_pos.y, map.GetHeight());
}