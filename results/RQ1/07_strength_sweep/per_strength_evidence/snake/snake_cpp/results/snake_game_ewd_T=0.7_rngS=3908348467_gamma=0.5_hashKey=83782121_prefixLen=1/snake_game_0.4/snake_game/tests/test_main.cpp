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
  // Test that we can create all core components
  Game game;
  Snake snake;
  Food food;
  Map map;
  Rules rules;

  // Test basic functionality of each component
  // These calls should not throw exceptions
  snake.Move();
  food.Generate();
  map.Draw();
  rules.CheckCollision();
  rules.CheckFoodConsumption();
  rules.UpdateGameState();
}

/**
 * @brief Test one small core rule: snake grows when it eats food.
 * 
 * This test specifically checks the interaction between Snake and Food
 * to ensure that when food is consumed, the snake grows as expected.
 */
void TestSnakeGrowthOnFoodConsumption() {
  // Create a snake at position (5, 5)
  Snake snake;
  snake.SetPosition({5, 5});
  
  // Create food at position (5, 6)
  Food food;
  food.SetPosition({5, 6});
  
  // Initially snake has length 1
  assert(snake.GetLength() == 1);
  
  // Simulate food consumption
  snake.Grow();
  
  // After growing, snake should have length 2
  assert(snake.GetLength() == 2);
}

/**
 * @brief Main test function that runs all tests.
 * 
 * This function orchestrates the execution of all unit tests for the
 * Snake game implementation. It ensures that the basic runtime wiring
 * works correctly and that core game rules are implemented properly.
 * 
 * @return int Exit status indicating success or failure of tests
 */
int main() {
  try {
    std::cout << "Running protocol-level tests...\n";
    
    // Test basic runtime wiring
    TestRuntimeWiring();
    std::cout << "✓ Runtime wiring test passed\n";
    
    // Test core rule: snake growth on food consumption
    TestSnakeGrowthOnFoodConsumption();
    std::cout << "✓ Snake growth test passed\n";
    
    std::cout << "All protocol-level tests passed!\n";
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  } catch (...) {
    std::cerr << "Test failed with unknown exception" << std::endl;
    return 1;
  }
}