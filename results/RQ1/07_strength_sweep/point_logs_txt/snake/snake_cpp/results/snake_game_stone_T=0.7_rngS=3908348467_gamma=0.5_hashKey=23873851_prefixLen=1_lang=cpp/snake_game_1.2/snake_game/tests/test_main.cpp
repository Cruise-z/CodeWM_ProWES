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
 * This test verifies that the core components can be instantiated and
 * that basic method calls work without throwing exceptions.
 */
void TestRuntimeWiring() {
  // Test that we can create a Game object
  Game game;
  
  // Test that we can create a Snake object
  Snake snake;
  
  // Test that we can create a Food object
  Food food;
  
  // Test that we can create a Map object
  Map map;
  
  // Test that we can create a Rules object
  Rules rules;
  
  std::cout << "Runtime wiring test passed." << std::endl;
}

/**
 * @brief Test one small core rule: snake movement.
 * 
 * This test verifies that the snake can move in the basic directions
 * and that its position updates correctly.
 */
void TestSnakeMovement() {
  // Create a snake at initial position (5, 5)
  Snake snake;
  
  // Move snake right
  snake.move(Direction::RIGHT);
  
  // Verify snake position after moving right
  auto position = snake.get_position();
  assert(position.first == 6 && position.second == 5);
  
  // Move snake down
  snake.move(Direction::DOWN);
  
  // Verify snake position after moving down
  position = snake.get_position();
  assert(position.first == 6 && position.second == 6);
  
  // Move snake left
  snake.move(Direction::LEFT);
  
  // Verify snake position after moving left
  position = snake.get_position();
  assert(position.first == 5 && position.second == 6);
  
  // Move snake up
  snake.move(Direction::UP);
  
  // Verify snake position after moving up
  position = snake.get_position();
  assert(position.first == 5 && position.second == 5);
  
  std::cout << "Snake movement test passed." << std::endl;
}

/**
 * @brief Main test function to run all tests.
 * 
 * This function runs all the unit tests for the Snake game implementation.
 * It follows the protocol requirements by focusing on core functionality
 * and avoiding environment-dependent behavior.
 * 
 * @return int Exit status of the test suite
 */
int main() {
  try {
    std::cout << "Running protocol-compliant tests..." << std::endl;
    
    // Run runtime wiring test
    TestRuntimeWiring();
    
    // Run core rule test
    TestSnakeMovement();
    
    std::cout << "All tests passed!" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}