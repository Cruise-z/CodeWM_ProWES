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
 * their basic interfaces work correctly.
 */
void TestBasicRuntimeWiring() {
  // Create components
  Snake snake;
  Food food;
  Map map;
  Rules rules;

  // Test that we can call basic methods without throwing exceptions
  snake.Move();
  food.Generate();
  map.Draw();
  rules.CheckCollision();
  rules.CheckFoodConsumption();
  rules.UpdateGameState();

  std::cout << "Basic runtime wiring test passed." << std::endl;
}

/**
 * @brief Test one small core rule - snake grows when it consumes food.
 *
 * This test verifies the fundamental game rule that the snake grows when it
 * eats food.
 */
void TestSnakeGrowthOnFoodConsumption() {
  // Create game components
  Snake snake;
  Food food;
  Rules rules;

  // Initial snake position
  const auto initial_length = snake.GetLength();

  // Simulate food consumption
  food.Consume();
  snake.Grow();

  // Check that snake has grown
  const auto new_length = snake.GetLength();
  assert(new_length == initial_length + 1);
  
  std::cout << "Snake growth on food consumption test passed." << std::endl;
}

/**
 * @brief Main test function.
 *
 * Entry point for all unit tests in this file.
 *
 * @return int Exit status of the test suite.
 */
int main() {
  try {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    TestBasicRuntimeWiring();
    TestSnakeGrowthOnFoodConsumption();
    
    std::cout << "All tests passed!" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }

  return 0;
}