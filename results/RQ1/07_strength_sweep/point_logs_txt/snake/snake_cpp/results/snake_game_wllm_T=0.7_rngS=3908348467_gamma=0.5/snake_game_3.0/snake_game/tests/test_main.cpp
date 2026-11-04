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
    // Actual run logic will be tested in other scenarios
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
  
  // Test another direction
  snake.Move(Direction::kUp);
  auto pos_after_up = snake.GetHeadPosition();
  assert(pos_after_up.x == 1 && pos_after_up.y == -1);
  
  std::cout << "Snake movement test passed\n";
}

// Test food generation and consumption
void TestFoodGenerationAndConsumption() {
  Food food;
  
  // Generate food at initial position
  Position initial_pos{5, 5};
  food.SetPosition(initial_pos);
  
  // Verify position
  Position generated_pos = food.GetPosition();
  assert(generated_pos.x == 5 && generated_pos.y == 5);
  
  // Consume food
  bool consumed = food.Consume();
  assert(consumed == true);
  
  // Try to consume again (should return false)
  bool consumed_twice = food.Consume();
  assert(consumed_twice == false);
  
  std::cout << "Food generation and consumption test passed\n";
}

// Test map boundaries
void TestMapBoundaries() {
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
  
  std::cout << "Map boundaries test passed\n";
}

// Test game rules for collision detection
void TestCollisionDetection() {
  // Create a simple scenario for collision testing
  Snake snake;
  Map map(10, 10);
  Rules rules;
  
  // Move snake to edge of map
  snake.Move(Direction::kRight);
  snake.Move(Direction::kRight);
  
  // Test collision with boundary
  Position snake_head = snake.GetHeadPosition();
  bool hit_boundary = !map.IsValidPosition(snake_head);
  assert(hit_boundary == true);
  
  std::cout << "Collision detection test passed\n";
}

int main() {
  std::cout << "Running protocol-level tests...\n";
  
  TestGameRuntimeWiring();
  TestSnakeMovement();
  TestFoodGenerationAndConsumption();
  TestMapBoundaries();
  TestCollisionDetection();
  
  std::cout << "All protocol-level tests passed!\n";
  return 0;
}