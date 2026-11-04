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

/**
 * @brief Test basic runtime wiring by creating objects and calling methods.
 *
 * This test ensures that the core components can be instantiated and that
 * basic method calls work as expected.
 */
void TestBasicRuntimeWiring() {
  // Test that we can create a Game object
  Game game;

  // Test that we can create other core components
  Snake snake;
  Food food;
  Map map;
  Rules rules;

  // Verify basic functionality
  assert(snake.GetPosition().size() == 1);
  assert(food.GetPosition().first == -1 && food.GetPosition().second == -1);  // Default invalid position
  assert(map.GetWidth() == 20);
  assert(map.GetHeight() == 20);
  
  std::cout << "Basic runtime wiring test passed." << std::endl;
}

/**
 * @brief Test one small core rule: snake movement.
 *
 * This test checks that the snake can move in a basic way.
 */
void TestSnakeMovement() {
  Snake snake;
  
  // Initial position should be (0, 0)
  auto initial_pos = snake.GetPosition();
  assert(initial_pos.size() == 1);
  assert(initial_pos[0].first == 0);
  assert(initial_pos[0].second == 0);
  
  // Move the snake
  snake.Move(Direction::kRight);
  
  // After moving right, head should be at (1, 0)
  auto new_pos = snake.GetPosition();
  assert(new_pos.size() == 1);
  assert(new_pos[0].first == 1);
  assert(new_pos[0].second == 0);
  
  std::cout << "Snake movement test passed." << std::endl;
}

/**
 * @brief Main function for running tests.
 *
 * This is the entry point for the test suite. It runs all the tests.
 *
 * @return int Exit status of the test suite.
 */
int main() {
  try {
    TestBasicRuntimeWiring();
    TestSnakeMovement();
    std::cout << "All tests passed!" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  return 0;
}