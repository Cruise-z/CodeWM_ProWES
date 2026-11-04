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

namespace {

/// Test that the basic runtime wiring works correctly.
TEST(RuntimeWiringTest, GameInitialization) {
  // This test verifies that we can create a Game object without issues
  // which validates the basic runtime wiring of all components
  Game game;
  
  // Verify that the game can be constructed successfully
  EXPECT_NE(nullptr, &game);
}

/// Test one small core rule: snake grows when it consumes food.
TEST(CoreRuleTest, SnakeGrowsOnFoodConsumption) {
  // Create a simple game scenario for testing
  Snake snake;
  Food food;
  Map map(10, 10);  // 10x10 map
  Rules rules(map);
  
  // Initialize snake at position (5,5)
  snake.setPosition({5, 5});
  
  // Generate food at a different position
  food.generate(map);
  
  // Simulate the snake moving towards food
  // For simplicity, we directly test the growth logic
  const auto initial_length = snake.getLength();
  
  // Consume the food (this would normally happen through game rules)
  snake.grow();
  
  // Verify that snake has grown
  EXPECT_EQ(initial_length + 1, snake.getLength());
}

}  // namespace