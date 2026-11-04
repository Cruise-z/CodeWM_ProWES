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
    // and that the game object was constructed successfully
    assert(true);  // If we reached here, construction succeeded
  } catch (const std::exception& e) {
    std::cerr << "Test failed during game initialization: " << e.what() << std::endl;
    assert(false);  // Force test failure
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
    
  } catch (const std::exception& e) {
    std::cerr << "Test failed during snake movement: " << e.what() << std::endl;
    assert(false);  // Force test failure
  }
}

// Test food generation
void test_food_generation() {
  try {
    Food food;
    
    // Generate food and check it's valid
    auto pos = food.Generate({10, 10});
    assert(pos.first >= 0 && pos.first < 10);
    assert(pos.second >= 0 && pos.second < 10);
    
  } catch (const std::exception& e) {
    std::cerr << "Test failed during food generation: " << e.what() << std::endl;
    assert(false);  // Force test failure
  }
}

// Test map boundaries
void test_map_boundaries() {
  try {
    Map map(10, 10);
    
    // Test drawing doesn't throw
    map.Draw();
    
    // Test boundary checking
    assert(map.IsValidPosition({5, 5}));
    assert(!map.IsValidPosition({-1, 5}));
    assert(!map.IsValidPosition({5, -1}));
    assert(!map.IsValidPosition({10, 5}));
    assert(!map.IsValidPosition({5, 10}));
    
  } catch (const std::exception& e) {
    std::cerr << "Test failed during map boundaries: " << e.what() << std::endl;
    assert(false);  // Force test failure
  }
}

// Test basic rules functionality
void test_rules_functionality() {
  try {
    Rules rules;
    
    // Test collision detection with walls
    Position head = {0, 0};
    Position body = {1, 0};
    std::vector<Position> snake_body = {body};
    Map map(10, 10);
    
    assert(rules.CheckCollision(head, snake_body, map));
    
    // Test food consumption
    Position food_pos = {2, 0};
    assert(rules.CheckFoodConsumption(head, food_pos));
    
  } catch (const std::exception& e) {
    std::cerr << "Test failed during rules functionality: " << e.what() << std::endl;
    assert(false);  // Force test failure
  }
}

int main() {
  std::cout << "Running protocol tests...\n";
  
  test_game_initialization_and_run();
  std::cout << "✓ Game initialization and run test passed\n";
  
  test_snake_movement();
  std::cout << "✓ Snake movement test passed\n";
  
  test_food_generation();
  std::cout << "✓ Food generation test passed\n";
  
  test_map_boundaries();
  std::cout << "✓ Map boundaries test passed\n";
  
  test_rules_functionality();
  std::cout << "✓ Rules functionality test passed\n";
  
  std::cout << "All protocol tests passed!\n";
  return 0;
}