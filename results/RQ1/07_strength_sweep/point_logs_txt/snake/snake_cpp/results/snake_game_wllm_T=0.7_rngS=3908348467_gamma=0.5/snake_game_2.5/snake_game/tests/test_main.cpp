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

// Test basic runtime wiring by creating a game instance and calling Run()
void TestGameRuntimeWiring() {
  try {
    Game game;
    // Just verify we can create the game object without exceptions
    // Actual run logic will be tested in integration scenarios
    std::cout << "Game object created successfully\n";
  } catch (const std::exception& e) {
    std::cerr << "Error creating game: " << e.what() << std::endl;
    assert(false && "Failed to create game object");
  }
}

// Test one small core rule: snake movement
void TestSnakeMovement() {
  Snake snake;
  
  // Test initial position
  auto initial_pos = snake.GetHeadPosition();
  assert(initial_pos.x == 0 && initial_pos.y == 0);
  
  // Test movement
  snake.Move(Direction::kRight);
  auto pos_after_move = snake.GetHeadPosition();
  assert(pos_after_move.x == 1 && pos_after_move.y == 0);
  
  // Test growth
  snake.Grow();
  auto pos_after_grow = snake.GetHeadPosition();
  assert(pos_after_grow.x == 2 && pos_after_grow.y == 0);
  
  std::cout << "Snake movement and growth tests passed\n";
}

// Test food generation
void TestFoodGeneration() {
  Food food;
  
  // Generate food at random position
  food.Generate();
  auto food_pos = food.GetPosition();
  
  // Verify food was generated (we can't check exact position due to randomness)
  assert(food_pos.x >= 0 && food_pos.y >= 0);
  
  std::cout << "Food generation test passed\n";
}

// Test map boundaries
void TestMapBoundaries() {
  Map map;
  
  // Test that map has valid dimensions
  auto bounds = map.GetBounds();
  assert(bounds.width > 0 && bounds.height > 0);
  
  std::cout << "Map boundaries test passed\n";
}

// Test basic game rules
void TestGameRules() {
  Rules rules;
  
  // Test collision detection (with boundaries)
  Position pos{0, 0};
  bool collision = rules.CheckCollision(pos, Map());
  assert(!collision); // Should not collide at origin
  
  // Test food consumption (simplified)
  Food food;
  food.Generate();
  bool consumed = rules.CheckFoodConsumption(pos, food);
  assert(!consumed); // Should not consume at wrong position
  
  std::cout << "Game rules test passed\n";
}

int main() {
  try {
    std::cout << "Starting protocol-level tests...\n";
    
    TestGameRuntimeWiring();
    TestSnakeMovement();
    TestFoodGeneration();
    TestMapBoundaries();
    TestGameRules();
    
    std::cout << "All protocol-level tests passed!\n";
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}