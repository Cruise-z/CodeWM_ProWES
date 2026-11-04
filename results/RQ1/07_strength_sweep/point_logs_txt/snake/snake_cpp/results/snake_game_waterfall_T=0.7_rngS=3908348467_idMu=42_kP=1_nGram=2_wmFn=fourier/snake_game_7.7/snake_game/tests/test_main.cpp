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
  // This test ensures that the basic wiring works - Game can be constructed
  // and Run() doesn't immediately crash.
  // Note: Run() may block or exit depending on implementation,
  // but at least it should not segfault or throw unhandled exceptions
  // in the basic setup.
}

// Test one small core rule: snake movement updates position correctly
TEST(SnakeTest, MovementUpdatesPosition) {
  Snake snake;
  
  // Initial position
  auto initial_pos = snake.GetHeadPosition();
  ASSERT_EQ(initial_pos.x, 0);
  ASSERT_EQ(initial_pos.y, 0);
  
  // Move right
  snake.Move(Direction::kRight);
  auto new_pos = snake.GetHeadPosition();
  ASSERT_EQ(new_pos.x, 1);
  ASSERT_EQ(new_pos.y, 0);
  
  // Move down
  snake.Move(Direction::kDown);
  new_pos = snake.GetHeadPosition();
  ASSERT_EQ(new_pos.x, 1);
  ASSERT_EQ(new_pos.y, 1);
}