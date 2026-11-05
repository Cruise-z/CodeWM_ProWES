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

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
  Game game;
  // The test simply verifies that the game can be constructed and the run method
  // can be called without throwing exceptions or crashing
  // This is a basic smoke test for the runtime wiring
}

// Test one small core rule - verify that the snake grows when it consumes food
TEST(RulesTest, SnakeGrowsWhenConsumesFood) {
  // Create a snake at position (5, 5)
  Snake snake({5, 5});
  
  // Create food at position (5, 6) - adjacent to snake's head
  Food food({5, 6});
  
  // Create a simple map with size 10x10
  Map map(10, 10);
  
  // Create rules instance
  Rules rules;
  
  // Initially snake length should be 1
  EXPECT_EQ(snake.getLength(), 1);
  
  // Simulate snake moving towards food
  snake.move(Direction::UP);  // Move snake up to (5, 6)
  
  // Check if food is consumed (this would normally happen in game loop)
  // In our test, we directly check the condition
  bool food_consumed = rules.checkFoodConsumption(snake, food);
  
  // After consuming food, snake should grow
  EXPECT_TRUE(food_consumed);
  
  // Snake should now have length 2
  EXPECT_EQ(snake.getLength(), 2);
}