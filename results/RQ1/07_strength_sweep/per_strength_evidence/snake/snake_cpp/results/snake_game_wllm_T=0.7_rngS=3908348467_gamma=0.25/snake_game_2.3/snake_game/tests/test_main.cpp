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
  assert(true); // Placeholder assertion
}

// Test one small core rule: snake movement
void TestSnakeMovement() {
  Snake snake({1, 1}, 3); // Start at (1,1) with initial length 3
  
  // Test initial position
  auto head = snake.GetHead();
  assert(head.x == 1 && head.y == 1);
  
  // Test movement
  snake.Move(Direction::kRight);
  head = snake.GetHead();
  assert(head.x == 2 && head.y == 1);
  
  // Test growth
  snake.Grow();
  assert(snake.GetLength() == 4);
}

// Test food generation and consumption
void TestFoodGenerationAndConsumption() {
  Food food;
  
  // Generate food at random position
  auto position = food.Generate({10, 10}); // Map size 10x10
  assert(position.x >= 0 && position.x < 10);
  assert(position.y >= 0 && position.y < 10);
  
  // Consume food (should change state)
  bool consumed = food.Consume();
  assert(consumed == true);
}

// Test map boundaries
void TestMapBoundaries() {
  Map map(10, 10);
  
  // Test valid positions
  Position pos1{5, 5};
  assert(map.IsValidPosition(pos1) == true);
  
  // Test invalid positions
  Position pos2{-1, 5};
  assert(map.IsValidPosition(pos2) == false);
  
  Position pos3{15, 5};
  assert(map.IsValidPosition(pos3) == false);
}

// Test collision detection
void TestCollisionDetection() {
  // Create a simple scenario for collision testing
  Snake snake({5, 5}, 3);
  Map map(10, 10);
  Rules rules;
  
  // Move snake to edge of map
  snake.Move(Direction::kRight);
  snake.Move(Direction::kRight);
  snake.Move(Direction::kRight);
  snake.Move(Direction::kRight);
  snake.Move(Direction::kRight);
  
  // Check if collision occurs at boundary
  Position head = snake.GetHead();
  bool collision = rules.CheckCollision(snake, map);
  assert(collision == false); // No collision yet
  
  // Move snake outside bounds
  snake.Move(Direction::kRight);
  head = snake.GetHead();
  collision = rules.CheckCollision(snake, map);
  assert(collision == true); // Collision expected now
}

int main() {
  try {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    TestBasicRuntimeWiring();
    std::cout << "✓ Basic runtime wiring test passed" << std::endl;
    
    TestSnakeMovement();
    std::cout << "✓ Snake movement test passed" << std::endl;
    
    TestFoodGenerationAndConsumption();
    std::cout << "✓ Food generation and consumption test passed" << std::endl;
    
    TestMapBoundaries();
    std::cout << "✓ Map boundaries test passed" << std::endl;
    
    TestCollisionDetection();
    std::cout << "✓ Collision detection test passed" << std::endl;
    
    std::cout << "All protocol-level tests passed!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
}