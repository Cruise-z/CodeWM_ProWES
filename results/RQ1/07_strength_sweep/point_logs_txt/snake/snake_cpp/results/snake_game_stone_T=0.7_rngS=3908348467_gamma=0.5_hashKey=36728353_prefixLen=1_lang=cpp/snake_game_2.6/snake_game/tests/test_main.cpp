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
 * their basic methods can be called without throwing exceptions.
 */
void TestBasicRuntimeWiring() {
  // Test that we can create all core components
  Game game;
  Snake snake;
  Food food;
  Map map;
  Rules rules;

  // Test basic method calls don't throw
  try {
    snake.move();
    food.generate();
    map.draw();
    rules.check_collision();
    rules.check_food_consumption();
    rules.update_game_state();
  } catch (...) {
    assert(false && "Basic method calls should not throw exceptions");
  }
}

/**
 * @brief Test one small core rule: snake grows when it eats food.
 * 
 * This test verifies the fundamental game rule that when the snake
 * consumes food, its length increases.
 */
void TestSnakeGrowthRule() {
  Snake snake;
  Food food;
  Rules rules;
  
  // Initialize snake at a known position
  snake.move(); // Move to set initial state
  
  // Simulate food being generated at a position
  Position food_pos{5, 5};
  food.set_position(food_pos);
  
  // Check that snake doesn't start with a size > 1
  assert(snake.get_length() == 1 && "Snake should start with length 1");
  
  // Simulate eating food (this would normally be handled by game loop)
  // For testing purposes, directly test the growth mechanism
  const auto original_length = snake.get_length();
  snake.grow();
  const auto new_length = snake.get_length();
  
  assert(new_length == original_length + 1 && "Snake should grow by 1 when eating food");
}

/**
 * @brief Main test entry point.
 * 
 * This function runs all unit tests for the core game logic.
 * 
 * @return int Exit status of the test suite.
 */
int main() {
  try {
    std::cout << "Running core game logic tests...\n";
    
    TestBasicRuntimeWiring();
    std::cout << "✓ Basic runtime wiring test passed.\n";
    
    TestSnakeGrowthRule();
    std::cout << "✓ Snake growth rule test passed.\n";
    
    std::cout << "All tests passed successfully!\n";
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  } catch (...) {
    std::cerr << "Test failed with unknown exception" << std::endl;
    return 1;
  }
  
  return 0;
}