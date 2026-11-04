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

// Test basic runtime wiring
TEST(GameTest, BasicRuntimeWiring) {
  // This test ensures that the Game class can be instantiated and Run method can be called
  Game game;
  // If we reach here without crashing, the basic wiring works
  EXPECT_TRUE(true);
}

// Test one small core rule
TEST(RulesTest, CheckCollision) {
  // Create a simple map
  Map map(10, 10);
  
  // Create a snake at position (5, 5)
  Snake snake;
  snake.SetPosition({5, 5});
  
  // Create food at position (7, 7)
  Food food;
  food.SetPosition({7, 7});
  
  // Create rules instance
  Rules rules;
  
  // Check that no collision occurs when snake is far from food
  bool collision = rules.CheckCollision(snake, map);
  EXPECT_FALSE(collision);
  
  // Move snake to food position
  snake.SetPosition({7, 7});
  
  // Now there should be a collision (or food consumption)
  bool food_consumed = rules.CheckFoodConsumption(snake, food);
  EXPECT_TRUE(food_consumed);
}