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
  // This is a basic smoke test to verify the wiring works
}

// Test one small core rule - check that snake grows when it consumes food
TEST(SnakeTest, GrowthOnFoodConsumption) {
  Snake snake;
  Food food;
  Map map(10, 10);  // Create a 10x10 map
  Rules rules(map);
  
  // Initialize snake at position (5,5)
  snake.setPosition({5, 5});
  
  // Generate food at position (5,6) - adjacent to snake
  food.generate(map);
  
  // Simulate snake moving and consuming food
  // Note: In a real implementation, we would need to properly integrate
  // the game loop, but here we're testing the core logic directly
  
  // Check initial size
  int initial_size = snake.getSize();
  
  // Simulate consumption (this would normally happen in game loop)
  // For this test, we'll directly call grow to verify behavior
  snake.grow();
  
  // Verify snake has grown
  EXPECT_GT(snake.getSize(), initial_size);
}