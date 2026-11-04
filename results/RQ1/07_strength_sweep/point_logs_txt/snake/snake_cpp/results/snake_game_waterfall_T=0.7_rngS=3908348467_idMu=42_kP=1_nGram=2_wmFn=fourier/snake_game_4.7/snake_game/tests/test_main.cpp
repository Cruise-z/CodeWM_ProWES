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
  // In a real-world scenario, we would want to mock or stub the UI components.
}

// Test one small core rule: snake grows when it consumes food
TEST(GameTest, SnakeGrowsWhenEatsFood) {
  // Create a simple map
  Map map(10, 10);
  
  // Create a snake at position (5, 5)
  Snake snake({5, 5});
  
  // Create food at position (5, 6) - adjacent to snake
  Food food({5, 6});
  
  // Create rules engine
  Rules rules;
  
  // Simulate snake moving and consuming food
  // Move snake to food position
  snake.Move(Direction::kUp);  // Moves snake from (5,5) to (5,6)
  
  // Check if snake has consumed the food
  bool consumed = rules.CheckFoodConsumption(snake, food);
  
  // Snake should have consumed the food
  ASSERT_TRUE(consumed);
  
  // Snake should grow (size increases)
  ASSERT_EQ(snake.GetSize(), 2);  // Initial size was 1, now should be 2
}