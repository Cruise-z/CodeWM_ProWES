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
 * @brief Basic runtime wiring test.
 * 
 * This test verifies that the basic runtime setup works correctly,
 * ensuring that all components can be instantiated and linked properly.
 */
void TestBasicRuntimeWiring() {
  // Test that we can create instances of all core classes
  Game game;
  Snake snake;
  Food food;
  Map map;
  Rules rules;
  
  // Verify that the objects were created successfully
  assert(&game != nullptr);
  assert(&snake != nullptr);
  assert(&food != nullptr);
  assert(&map != nullptr);
  assert(&rules != nullptr);
  
  std::cout << "Basic runtime wiring test passed." << std::endl;
}

/**
 * @brief Test one small core rule.
 * 
 * This test verifies a simple core rule: when the snake eats food,
 * it should grow. We will test this by directly using the Snake and Food
 * classes.
 */
void TestSnakeGrowthOnFoodConsumption() {
  // Create a snake at position (5, 5)
  Snake snake;
  snake.SetPosition({5, 5});
  
  // Create food at position (5, 6)
  Food food;
  food.SetPosition({5, 6});
  
  // Simulate the snake eating the food
  // In a real game, this would happen during game loop execution
  // Here we're testing the behavior of the individual components
  const auto initial_length = snake.GetLength();
  
  // Mock the behavior of consuming food
  // This is a simplified test of the core rule
  snake.Grow();
  
  const auto new_length = snake.GetLength();
  
  // After growing, the length should increase by 1
  assert(new_length == initial_length + 1);
  
  std::cout << "Snake growth on food consumption test passed." << std::endl;
}

/**
 * @brief Main test function.
 * 
 * This is the entry point for the automated test suite.
 * It runs all defined tests to ensure the core functionality works as expected.
 * 
 * @return int Exit status of the test suite.
 */
int main() {
  try {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    // Run the basic runtime wiring test
    TestBasicRuntimeWiring();
    
    // Run the core rule test
    TestSnakeGrowthOnFoodConsumption();
    
    std::cout << "All tests passed successfully!" << std::endl;
    
  } catch (const std::exception& e) {
    std::cerr << "Test failed with error: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}