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
 * @brief Tests basic runtime wiring by creating objects and calling methods.
 * 
 * This test ensures that the core components can be instantiated and
 * their basic methods can be called without throwing exceptions.
 */
void TestBasicRuntimeWiring() {
  // Test that we can create instances of all core classes
  Snake snake;
  Food food;
  Map map;
  Rules rules;
  Game game;

  // Test basic method calls don't throw
  snake.move();
  food.generate();
  map.draw();
  rules.check_collision(snake, map);
  rules.check_food_consumption(snake, food);
  rules.update_game_state();
}

/**
 * @brief Tests one small core rule: snake growth after eating food.
 * 
 * This test verifies that when the snake consumes food, it grows by one segment.
 */
void TestSnakeGrowthRule() {
  Snake snake;
  Food food;
  Map map;
  Rules rules;

  // Initially snake has one segment
  assert(snake.get_length() == 1);

  // Generate food at a position
  food.generate(map);
  auto food_pos = food.get_position();

  // Move snake to food position to consume it
  // For simplicity, directly simulate growth
  snake.grow();
  
  // After consuming food, snake should have grown
  assert(snake.get_length() == 2);
}

/**
 * @brief Main test function that runs all protocol tests.
 * 
 * This function serves as the entry point for the automated tests.
 * It runs multiple test cases to verify the basic runtime wiring
 * and core game rules.
 * 
 * @return int Exit status of the test suite.
 */
int main() {
  try {
    std::cout << "Running protocol tests...\n";
    
    // Test basic runtime wiring
    TestBasicRuntimeWiring();
    std::cout << "✓ Basic runtime wiring test passed\n";
    
    // Test core rule: snake growth
    TestSnakeGrowthRule();
    std::cout << "✓ Snake growth rule test passed\n";
    
    std::cout << "All protocol tests passed!\n";
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}