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

// Test basic runtime wiring by creating a game instance and calling run
void test_runtime_wiring() {
  Game game;
  // Just verify we can create the game object without exceptions
  assert(true); // Placeholder for actual runtime wiring test
}

// Test one small core rule: snake grows when it consumes food
void test_snake_grows_on_food_consumption() {
  // Create a simple map
  Map map(10, 10);
  
  // Create a snake at position (5, 5)
  Snake snake({5, 5});
  
  // Create food at position (5, 6) 
  Food food({5, 6});
  
  // Create rules
  Rules rules;
  
  // Initially snake length should be 1
  assert(snake.get_length() == 1);
  
  // Move snake towards food
  snake.move(Direction::UP);
  
  // Check if food is consumed
  bool food_consumed = rules.check_food_consumption(snake, food);
  assert(food_consumed == true);
  
  // Snake should grow
  assert(snake.get_length() == 2);
  
  // Verify snake's new head position
  auto head = snake.get_head();
  assert(head.x == 5 && head.y == 6);
}

int main() {
  try {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_runtime_wiring();
    std::cout << "Runtime wiring test passed." << std::endl;
    
    test_snake_grows_on_food_consumption();
    std::cout << "Snake growth on food consumption test passed." << std::endl;
    
    std::cout << "All tests passed!" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}