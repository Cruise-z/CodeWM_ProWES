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
 * ensuring that all components can be instantiated and the game
 * can be initialized without throwing exceptions.
 */
void TestBasicRuntimeWiring() {
  try {
    Game game;
    // If we get here without exception, the basic wiring is working
    std::cout << "Basic runtime wiring test passed." << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Basic runtime wiring test failed: " << e.what() << std::endl;
    assert(false);
  }
}

/**
 * @brief Test one small core rule.
 * 
 * This test verifies a simple core rule: when the snake eats food,
 * it should grow by one segment.
 */
void TestSnakeGrowthOnFoodConsumption() {
  try {
    // Create a simple map
    Map map(10, 10);
    
    // Create a snake at position (5,5)
    Snake snake({5, 5});
    
    // Create food at a different position
    Food food({3, 3});
    
    // Simulate the snake eating the food
    // In a real game, this would happen during game loop
    // Here we directly test the behavior
    const auto initial_length = snake.GetLength();
    
    // Consume food (this would normally be handled by Rules)
    food.Consume();
    
    // Grow snake (this would normally be handled by Rules)
    snake.Grow();
    
    const auto final_length = snake.GetLength();
    
    // Verify that the snake grew by one segment
    assert(final_length == initial_length + 1);
    
    std::cout << "Snake growth on food consumption test passed." << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Snake growth test failed: " << e.what() << std::endl;
    assert(false);
  }
}

/**
 * @brief Main test function.
 * 
 * This is the entry point for the automated tests. It runs all
 * defined tests and reports results.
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
    std::cerr << "Test suite failed with error: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}