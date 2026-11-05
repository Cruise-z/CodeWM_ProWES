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
 * This test ensures that the core components can be instantiated and
 * their basic methods can be called without throwing exceptions.
 */
void TestBasicRuntimeWiring() {
  // Test that we can create a Game object
  Game game;
  
  // Test that we can create other core components
  Snake snake;
  Food food;
  Map map;
  Rules rules;
  
  // Test basic method calls
  snake.move();
  food.generate();
  map.draw();
  rules.check_collision();
  rules.check_food_consumption();
  rules.update_game_state();
  
  std::cout << "Basic runtime wiring test passed." << std::endl;
}

/**
 * @brief Test one small core rule: snake growth after eating food.
 * 
 * This test verifies that when the snake consumes food, it grows correctly.
 */
void TestSnakeGrowthRule() {
  // Create a snake at position (5, 5)
  Snake snake;
  // Initially snake has one segment
  assert(snake.get_length() == 1);
  
  // Simulate food being consumed
  snake.grow();
  
  // After growing, snake should have two segments
  assert(snake.get_length() == 2);
  
  std::cout << "Snake growth rule test passed." << std::endl;
}

/**
 * @brief Main test function that runs all tests.
 * 
 * This function orchestrates running the basic runtime wiring test
 * and the core rule test.
 * 
 * @return int Exit status of the test suite
 */
int main() {
  try {
    TestBasicRuntimeWiring();
    TestSnakeGrowthRule();
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
}