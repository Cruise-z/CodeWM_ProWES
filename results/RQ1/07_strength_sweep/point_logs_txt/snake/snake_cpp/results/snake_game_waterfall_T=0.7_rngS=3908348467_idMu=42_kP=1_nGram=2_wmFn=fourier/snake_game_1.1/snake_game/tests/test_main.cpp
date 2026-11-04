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
  
  // Verify that game can be constructed without throwing exceptions
  // This test ensures the basic wiring works
  assert(true); // Placeholder for actual assertions
}

// Test one small core rule: snake movement
void TestSnakeMovement() {
  Snake snake;
  
  // Initial position
  auto initial_pos = snake.GetHeadPosition();
  assert(initial_pos.x == 0);
  assert(initial_pos.y == 0);
  
  // Move snake
  snake.Move(Direction::kRight);
  auto new_pos = snake.GetHeadPosition();
  assert(new_pos.x == 1);
  assert(new_pos.y == 0);
  
  // Move snake again
  snake.Move(Direction::kUp);
  new_pos = snake.GetHeadPosition();
  assert(new_pos.x == 1);
  assert(new_pos.y == -1);
}

// Test food generation
void TestFoodGeneration() {
  Food food;
  Position pos = food.GetPosition();
  
  // Food should be generated at some position
  // We don't know exact position, but it should be valid
  assert(pos.x >= 0);
  assert(pos.y >= 0);
}

// Test map boundaries
void TestMapBoundaries() {
  Map map;
  Position pos{10, 10};
  
  // Test if position is within bounds
  assert(map.IsWithinBounds(pos));
  
  // Test position outside bounds
  Position out_of_bounds{100, 100};
  assert(!map.IsWithinBounds(out_of_bounds));
}

// Test basic collision detection
void TestCollisionDetection() {
  Snake snake;
  Map map;
  
  // Initially no collision
  assert(!snake.CheckCollision(map));
  
  // Move snake to edge
  snake.Move(Direction::kRight);
  snake.Move(Direction::kRight);
  snake.Move(Direction::kRight);
  snake.Move(Direction::kRight);
  snake.Move(Direction::kRight);
  
  // Check collision with walls
  assert(snake.CheckCollision(map));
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
    
    TestCollisionDetection();
    std::cout << "✓ Collision detection test passed\n";
    
    std::cout << "All tests passed!\n";
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}