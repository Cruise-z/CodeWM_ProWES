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
  
  // Test that we can create other core components
  Snake snake;
  Food food;
  Map map;
  Rules rules;
  
  // Test basic method calls don't throw
  snake.Move();  // Should not throw
  food.Generate();  // Should not throw
  map.Draw();  // Should not throw
  rules.CheckCollision();  // Should not throw
  rules.CheckFoodConsumption();  // Should not throw
  rules.UpdateGameState();  // Should not throw
  
  std::cout << "Runtime wiring test passed." << std::endl;
}

/**
 * @brief Test one small core rule: snake movement.
 * 
 * This test checks that the snake moves correctly when requested.
 */
void TestSnakeMovement() {
  Snake snake;
  
  // Get initial position
  auto initial_pos = snake.GetPosition();
  
  // Move the snake
  snake.Move();
  
  // Check that position changed (simple check)
  auto new_pos = snake.GetPosition();
  
  // Basic assertion - positions should be different after moving
  assert(initial_pos != new_pos);
  
  std::cout << "Snake movement test passed." << std::endl;
}

/**
 * @brief Main test function that runs all tests.
 * 
 * This function orchestrates the execution of all unit tests for the
 * Snake game components. It ensures that the basic runtime wiring works
 * and that one core rule (snake movement) functions correctly.
 * 
 * @return int Exit status of the test suite
 */
int main() {
  try {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    TestRuntimeWiring();
    TestSnakeMovement();
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
}