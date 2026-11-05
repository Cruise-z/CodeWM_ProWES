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

// Test basic runtime wiring by creating objects and calling methods
void test_runtime_wiring() {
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
  
  std::cout << "Runtime wiring test passed" << std::endl;
}

// Test one small core rule: snake movement
void test_snake_movement() {
  Snake snake;
  
  // Test initial position
  auto initial_pos = snake.get_position();
  assert(initial_pos.size() == 1);
  assert(initial_pos[0].first == 0);
  assert(initial_pos[0].second == 0);
  
  // Test moving right
  snake.move(Direction::RIGHT);
  auto pos_after_move = snake.get_position();
  assert(pos_after_move.size() == 1);
  assert(pos_after_move[0].first == 1);
  assert(pos_after_move[0].second == 0);
  
  // Test growing
  snake.grow();
  auto pos_after_grow = snake.get_position();
  assert(pos_after_grow.size() == 2);
  assert(pos_after_grow[0].first == 1);
  assert(pos_after_grow[0].second == 0);
  assert(pos_after_grow[1].first == 1);
  assert(pos_after_grow[1].second == 0);
  
  std::cout << "Snake movement test passed" << std::endl;
}

int main() {
  try {
    test_runtime_wiring();
    test_snake_movement();
    std::cout << "All tests passed!" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  return 0;
}