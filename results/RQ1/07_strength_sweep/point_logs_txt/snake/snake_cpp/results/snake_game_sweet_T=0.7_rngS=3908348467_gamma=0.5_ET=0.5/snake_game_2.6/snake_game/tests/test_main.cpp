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
  
  std::cout << "Snake movement test passed" << std::endl;
}

// Test food generation and consumption
void test_food_generation_and_consumption() {
  Food food;
  
  // Generate food at initial position
  food.generate(0, 0);
  
  // Check that food was generated
  assert(food.get_position().first == 0);
  assert(food.get_position().second == 0);
  
  // Consume the food
  bool consumed = food.consume();
  assert(consumed == true);
  
  // Check that food is no longer active
  assert(food.get_position().first == -1);
  assert(food.get_position().second == -1);
  
  std::cout << "Food generation and consumption test passed" << std::endl;
}

// Test map boundaries
void test_map_boundaries() {
  Map map;
  
  // Test that map has valid dimensions
  auto bounds = map.get_bounds();
  assert(bounds.first > 0);
  assert(bounds.second > 0);
  
  // Test drawing the map (should not crash)
  map.draw();
  
  std::cout << "Map boundaries test passed" << std::endl;
}

// Test game rules
void test_game_rules() {
  Rules rules;
  
  // Test collision detection with boundaries (simple case)
  bool collision = rules.check_collision({{1, 1}}, 0, 0);  // Snake at (1,1), map size 0x0
  assert(collision == true);
  
  // Test food consumption (simple case)
  bool food_consumed = rules.check_food_consumption({{0, 0}}, {0, 0});
  assert(food_consumed == true);
  
  std::cout << "Game rules test passed" << std::endl;
}

int main() {
  try {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_runtime_wiring();
    test_snake_movement();
    test_food_generation_and_consumption();
    test_map_boundaries();
    test_game_rules();
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
}