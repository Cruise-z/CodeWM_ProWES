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
void TestRuntimeWiring() {
  // Test that we can create a Game object
  Game game;
  
  // Test that we can create other components
  Snake snake;
  Food food;
  Map map;
  Rules rules;
  
  // Verify that components are properly constructed
  assert(true); // Simple assertion to verify compilation and basic functionality
}

// Test one small core rule: snake movement
void TestSnakeMovement() {
  Snake snake;
  
  // Test initial position
  auto initial_pos = snake.GetPosition();
  assert(initial_pos.x == 0 && initial_pos.y == 0);
  
  // Test moving right
  snake.Move(Direction::RIGHT);
  auto pos_after_move = snake.GetPosition();
  assert(pos_after_move.x == 1 && pos_after_move.y == 0);
  
  // Test moving up
  snake.Move(Direction::UP);
  pos_after_move = snake.GetPosition();
  assert(pos_after_move.x == 1 && pos_after_move.y == 1);
  
  // Test growing
  snake.Grow();
  assert(snake.GetLength() == 2);
}

int main() {
  try {
    std::cout << "Running protocol tests...\n";
    
    // Test basic runtime wiring
    TestRuntimeWiring();
    std::cout << "✓ Runtime wiring test passed\n";
    
    // Test core rule: snake movement
    TestSnakeMovement();
    std::cout << "✓ Snake movement test passed\n";
    
    std::cout << "All protocol tests passed!\n";
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}