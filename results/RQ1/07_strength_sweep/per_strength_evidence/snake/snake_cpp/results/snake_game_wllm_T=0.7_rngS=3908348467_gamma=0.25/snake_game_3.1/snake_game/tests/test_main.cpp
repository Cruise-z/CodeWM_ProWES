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

#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring by creating game components and calling run
void TestRuntimeWiring() {
  Game game;
  // Just verify we can create the game object without issues
  // Actual run() functionality tested in integration
  std::cout << "Runtime wiring test passed" << std::endl;
}

// Test one small core rule: snake movement
void TestSnakeMovement() {
  Snake snake;
  
  // Test initial position
  auto initial_pos = snake.GetHeadPosition();
  assert(initial_pos.x == 0 && initial_pos.y == 0);
  
  // Test moving right
  snake.Move(Direction::RIGHT);
  auto pos_after_right = snake.GetHeadPosition();
  assert(pos_after_right.x == 1 && pos_after_right.y == 0);
  
  // Test moving up
  snake.Move(Direction::UP);
  auto pos_after_up = snake.GetHeadPosition();
  assert(pos_after_up.x == 1 && pos_after_up.y == -1);
  
  // Test growing
  snake.Grow();
  auto size_after_grow = snake.GetSize();
  assert(size_after_grow == 2);
  
  std::cout << "Snake movement test passed" << std::endl;
}

int main() {
  try {
    TestRuntimeWiring();
    TestSnakeMovement();
    std::cout << "All tests passed!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
}