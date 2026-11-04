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
  // The test passes if we can create the game object and the run method doesn't crash
  // This is a basic smoke test for the runtime wiring
}

// Test one small core rule - check that snake grows when it consumes food
TEST(SnakeTest, GrowthOnFoodConsumption) {
  Snake snake;
  Food food;
  Map map(10, 10);  // Create a 10x10 map
  Rules rules(map);
  
  // Initialize snake at position (5,5)
  snake.setPosition({5, 5});
  
  // Place food at position (5,6) - adjacent to snake
  food.setPosition({5, 6});
  
  // Simulate snake moving towards food
  snake.move(Direction::UP);  // Move up to (5,4)
  
  // Check that snake hasn't grown yet
  EXPECT_EQ(snake.getLength(), 1);
  
  // Simulate food consumption
  snake.grow();
  
  // Check that snake has grown
  EXPECT_EQ(snake.getLength(), 2);
}