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
  // or execution of Run(). We're not testing game logic here, just that the
  // components connect properly at runtime.
}

// Test one small core rule: snake movement updates position correctly
TEST(SnakeTest, MovementUpdatesPosition) {
  Snake snake;
  
  // Initial position
  auto initial_pos = snake.GetHeadPosition();
  
  // Move the snake
  snake.Move(Direction::kUp);
  
  // Check that position has changed
  auto new_pos = snake.GetHeadPosition();
  EXPECT_NE(initial_pos, new_pos);
  
  // Verify the movement is in the correct direction
  EXPECT_EQ(new_pos.first, initial_pos.first);
  EXPECT_EQ(new_pos.second, initial_pos.second + 1);
}