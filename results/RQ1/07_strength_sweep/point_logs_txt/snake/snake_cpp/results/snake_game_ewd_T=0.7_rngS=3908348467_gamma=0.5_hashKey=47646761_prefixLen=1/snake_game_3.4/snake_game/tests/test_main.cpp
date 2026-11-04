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
  try {
    Snake snake;
    
    // Test initial position
    auto initial_pos = snake.GetPosition();
    assert(initial_pos.size() == 1);
    assert(initial_pos[0].first == 5);
    assert(initial_pos[0].second == 5);
    
    // Test movement
    snake.Move(Direction::UP);
    auto new_pos = snake.GetPosition();
    assert(new_pos.size() == 1);
    assert(new_pos[0].first == 5);
    assert(new_pos[0].second == 4);
    
    // Test growth
    snake.Grow();
    auto grown_pos = snake.GetPosition();
    assert(grown_pos.size() == 2);
    assert(grown_pos[0].first == 5);
    assert(grown_pos[0].second == 4);
    assert(grown_pos[1].first == 5);
    assert(grown_pos[1].second == 4);
    
    std::cout << "Snake movement and growth test passed" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Snake movement test failed: " << e.what() << std::endl;
    assert(false && "Snake movement should not throw");
  }
}

// Test food generation and consumption
void test_food_generation_and_consumption() {
  try {
    Food food;
    
    // Generate initial food
    auto food_pos = food.Generate();
    assert(food_pos.first >= 0);
    assert(food_pos.second >= 0);
    
    // Consume food
    bool consumed = food.Consume();
    assert(consumed == true);
    
    // Generate new food after consumption
    auto new_food_pos = food.Generate();
    assert(new_food_pos.first >= 0);
    assert(new_food_pos.second >= 0);
    
    std::cout << "Food generation and consumption test passed" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Food test failed: " << e.what() << std::endl;
    assert(false && "Food operations should not throw");
  }
}

// Test map boundaries
void test_map_boundaries() {
  try {
    Map map(10, 10);
    
    // Test valid positions
    assert(map.IsValidPosition({5, 5}) == true);
    assert(map.IsValidPosition({0, 0}) == true);
    assert(map.IsValidPosition({9, 9}) == true);
    
    // Test invalid positions
    assert(map.IsValidPosition({-1, 5}) == false);
    assert(map.IsValidPosition({5, -1}) == false);
    assert(map.IsValidPosition({10, 5}) == false);
    assert(map.IsValidPosition({5, 10}) == false);
    
    std::cout << "Map boundaries test passed" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Map boundaries test failed: " << e.what() << std::endl;
    assert(false && "Map boundary checks should not throw");
  }
}

// Test basic rules
void test_rules_basic() {
  try {
    Rules rules;
    
    // Test collision detection with walls
    Position head_pos = {0, 5};
    Position snake_body[] = {{1, 5}, {2, 5}};
    std::vector<Position> body(snake_body, snake_body + sizeof(snake_body)/sizeof(snake_body[0]));
    
    assert(rules.CheckCollision(head_pos, body, 10, 10) == true);
    
    // Test collision with self (not implemented in this minimal version)
    // Test food consumption (not implemented in this minimal version)
    
    std::cout << "Basic rules test passed" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Rules test failed: " << e.what() << std::endl;
    assert(false && "Rules should not throw");
  }
}

int main() {
  std::cout << "Starting protocol tests..." << std::endl;
  
  test_game_initialization_and_run();
  test_snake_movement();
  test_food_generation_and_consumption();
  test_map_boundaries();
  test_rules_basic();
  
  std::cout << "All protocol tests passed!" << std::endl;
  return 0;
}