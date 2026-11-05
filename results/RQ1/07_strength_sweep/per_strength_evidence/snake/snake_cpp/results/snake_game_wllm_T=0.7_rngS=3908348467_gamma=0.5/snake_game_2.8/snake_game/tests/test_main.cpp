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
  auto pos = snake.GetHeadPosition();
  assert(pos.first == 0 && pos.second == 0);
  
  // Test movement
  snake.Move(Direction::UP);
  pos = snake.GetHeadPosition();
  assert(pos.first == 0 && pos.second == -1);
  
  snake.Move(Direction::RIGHT);
  pos = snake.GetHeadPosition();
  assert(pos.first == 1 && pos.second == -1);
  
  std::cout << "Snake movement test passed\n";
}

// Test food generation
void TestFoodGeneration() {
  Food food;
  
  // Generate food at initial position
  food.Generate(10, 10);
  auto pos = food.GetPosition();
  assert(pos.first >= 0 && pos.first < 10);
  assert(pos.second >= 0 && pos.second < 10);
  
  std::cout << "Food generation test passed\n";
}

// Test map boundaries
void TestMapBoundaries() {
  Map map(20, 15);
  
  // Test valid positions
  assert(map.IsValidPosition({5, 5}));
  assert(map.IsValidPosition({0, 0}));
  assert(map.IsValidPosition({19, 14}));
  
  // Test invalid positions
  assert(!map.IsValidPosition({-1, 5}));
  assert(!map.IsValidPosition({20, 5}));
  assert(!map.IsValidPosition({5, -1}));
  assert(!map.IsValidPosition({5, 15}));
  
  std::cout << "Map boundaries test passed\n";
}

// Test collision detection
void TestCollisionDetection() {
  Snake snake;
  Map map(10, 10);
  Rules rules;
  
  // Test no collision initially
  assert(!rules.CheckCollision(snake, map));
  
  // Move snake to edge (collision should occur)
  snake.Move(Direction::UP);
  snake.Move(Direction::UP);
  snake.Move(Direction::UP);
  snake.Move(Direction::UP);
  snake.Move(Direction::UP);
  
  // Now snake's head is at (0, -5) which is outside map
  assert(rules.CheckCollision(snake, map));
  
  std::cout << "Collision detection test passed\n";
}

int main() {
  std::cout << "Running protocol-level tests...\n";
  
  TestGameRuntimeWiring();
  TestSnakeMovement();
  TestFoodGeneration();
  TestMapBoundaries();
  TestCollisionDetection();
  
  std::cout << "All protocol-level tests passed!\n";
  return 0;
}