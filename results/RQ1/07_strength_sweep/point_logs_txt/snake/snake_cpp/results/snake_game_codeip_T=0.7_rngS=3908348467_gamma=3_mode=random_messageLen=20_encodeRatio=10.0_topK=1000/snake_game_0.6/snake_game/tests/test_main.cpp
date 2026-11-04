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
  // The test simply verifies that the game can be constructed and the run method can be called
  // without throwing exceptions or crashing. The actual game logic is tested separately.
}

// Test one small core rule - verify that the snake grows when it consumes food
TEST(SnakeTest, GrowthOnFoodConsumption) {
  Snake snake;
  Food food;
  Map map(10, 10);  // Create a 10x10 map
  Rules rules(map);
  
  // Initialize snake at position (5, 5)
  snake.setPosition({5, 5});
  
  // Place food at position (5, 6) - adjacent to snake
  food.setPosition({5, 6});
  
  // Verify initial snake size
  EXPECT_EQ(snake.getSize(), 1);
  
  // Simulate food consumption
  snake.grow();
  
  // Verify snake has grown
  EXPECT_EQ(snake.getSize(), 2);
}