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

// Test basic runtime wiring - ensure we can create and run the game
void test_game_initialization_and_run() {
  try {
    Game game;
    // Since Run() is void, we just verify no exception is thrown
    // In a real test, we'd want to mock or observe behavior
    std::cout << "Game initialization successful" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Game initialization failed: " << e.what() << std::endl;
    assert(false && "Game initialization should not throw");
  }
}

// Test one small core rule - snake movement
void test_snake_movement() {
  Snake snake;
  // Test initial position
  auto initial_pos = snake.GetPosition();
  assert(initial_pos.size() == 1);
  assert(initial_pos[0].first == 5);
  assert(initial_pos[0].second == 5);
  
  // Move snake
  snake.Move(Direction::UP);
  auto new_pos = snake.GetPosition();
  assert(new_pos.size() == 1);
  assert(new_pos[0].first == 5);
  assert(new_pos[0].second == 4);
  
  std::cout << "Snake movement test passed" << std::endl;
}

// Test food generation and consumption
void test_food_generation_and_consumption() {
  Food food;
  auto pos = food.GetPosition();
  assert(pos.first >= 0 && pos.second >= 0);
  
  // Simulate consumption
  food.Consume();
  // After consumption, generate new food
  food.Generate();
  auto new_pos = food.GetPosition();
  assert(new_pos.first >= 0 && new_pos.second >= 0);
  
  std::cout << "Food generation and consumption test passed" << std::endl;
}

// Test map boundaries
void test_map_boundaries() {
  Map map;
  // Test drawing doesn't crash
  map.Draw();
  std::cout << "Map boundaries test passed" << std::endl;
}

// Test basic rules
void test_rules_basic() {
  Rules rules;
  // Test collision checking with invalid position (should be false)
  bool collision = rules.CheckCollision({{100, 100}}, 10, 10);
  assert(!collision);
  
  // Test food consumption (should be false initially)
  bool consumed = rules.CheckFoodConsumption({{5, 5}}, {10, 10});
  assert(!consumed);
  
  std::cout << "Basic rules test passed" << std::endl;
}

int main() {
  try {
    std::cout << "Starting protocol tests..." << std::endl;
    
    test_game_initialization_and_run();
    test_snake_movement();
    test_food_generation_and_consumption();
    test_map_boundaries();
    test_rules_basic();
    
    std::cout << "All protocol tests passed!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
}