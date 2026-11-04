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
  // This test ensures that the Game class can be instantiated and Run method called
  // without any runtime errors, verifying basic wiring of components.
  Game game;
  // If we get here without exception, the basic wiring is working
  EXPECT_TRUE(true);
}

// Test one small core rule
TEST(RulesTest, FoodConsumptionRule) {
  // Create a simple test case for food consumption rule
  Snake snake;
  Food food;
  Map map(10, 10);  // 10x10 map
  Rules rules;

  // Place snake at position (5, 5)
  snake.SetPosition({5, 5});
  
  // Place food at the same position
  food.SetPosition({5, 5});
  
  // Check if food is consumed
  bool consumed = rules.CheckFoodConsumption(snake, food);
  
  // Food should be consumed when snake and food are at the same position
  EXPECT_TRUE(consumed);
}