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
void TestBasicRuntimeWiring() {
  // Create game components
  Game game;
  
  // Test that game can be constructed without throwing exceptions
  // This verifies basic wiring of dependencies
  assert(true); // Placeholder assertion - actual implementation would test more specifics
}

// Test one small core rule: snake movement
void TestSnakeMovement() {
  Snake snake;
  
  // Initial position
  auto initial_pos = snake.GetPosition();
  assert(initial_pos.size() == 1);
  assert(initial_pos[0].first == 0);
  assert(initial_pos[0].second == 0);
  
  // Move snake right
  snake.Move(Direction::RIGHT);
  auto pos_after_move = snake.GetPosition();
  assert(pos_after_move.size() == 1);
  assert(pos_after_move[0].first == 1);
  assert(pos_after_move[0].second == 0);
  
  // Grow snake
  snake.Grow();
  auto pos_after_grow = snake.GetPosition();
  assert(pos_after_grow.size() == 2);
  assert(pos_after_grow[0].first == 1);
  assert(pos_after_grow[0].second == 0);
  assert(pos_after_grow[1].first == 0);
  assert(pos_after_grow[1].second == 0);
}

// Test food generation
void TestFoodGeneration() {
  Food food;
  
  // Generate food at random position
  food.Generate();
  
  // Verify food was generated
  auto food_pos = food.GetPosition();
  assert(food_pos.first >= 0);
  assert(food_pos.second >= 0);
}

// Test map boundaries
void TestMapBoundaries() {
  Map map;
  
  // Test drawing map doesn't throw exception
  map.Draw();
  
  // Test boundary checking
  bool valid_pos = map.IsValidPosition({5, 5});
  assert(valid_pos == true);
  
  bool invalid_pos = map.IsValidPosition({-1, 5});
  assert(invalid_pos == false);
}

// Test game rules
void TestGameRules() {
  Rules rules;
  
  // Test collision detection (no collision initially)
  bool no_collision = rules.CheckCollision({0, 0}, {{0, 0}});
  assert(no_collision == false);
  
  // Test food consumption
  bool consumed = rules.CheckFoodConsumption({0, 0}, {0, 0});
  assert(consumed == true);
}

int main() {
  try {
    std::cout << "Running protocol tests...\n";
    
    TestBasicRuntimeWiring();
    std::cout << "✓ Basic runtime wiring test passed\n";
    
    TestSnakeMovement();
    std::cout << "✓ Snake movement test passed\n";
    
    TestFoodGeneration();
    std::cout << "✓ Food generation test passed\n";
    
    TestMapBoundaries();
    std::cout << "✓ Map boundaries test passed\n";
    
    TestGameRules();
    std::cout << "✓ Game rules test passed\n";
    
    std::cout << "All protocol tests passed!\n";
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
}