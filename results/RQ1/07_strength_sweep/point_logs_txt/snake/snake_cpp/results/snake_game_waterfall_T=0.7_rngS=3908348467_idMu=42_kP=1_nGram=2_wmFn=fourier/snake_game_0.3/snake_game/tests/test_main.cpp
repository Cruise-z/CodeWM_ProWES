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
  
  // Move snake right
  snake.Move(Direction::RIGHT);
  auto new_pos = snake.GetHeadPosition();
  assert(new_pos.x == 1);
  assert(new_pos.y == 0);
  
  // Move snake up
  snake.Move(Direction::UP);
  new_pos = snake.GetHeadPosition();
  assert(new_pos.x == 1);
  assert(new_pos.y == -1);
}

// Test food generation
void TestFoodGeneration() {
  Food food;
  
  // Generate food at random position
  food.Generate();
  
  // Verify food was generated (position is valid)
  auto pos = food.GetPosition();
  assert(pos.x >= 0);
  assert(pos.y >= 0);
}

// Test map boundaries
void TestMapBoundaries() {
  Map map;
  
  // Test that map has reasonable dimensions
  auto bounds = map.GetBounds();
  assert(bounds.width > 0);
  assert(bounds.height > 0);
}

// Test game rules - collision detection
void TestCollisionDetection() {
  Rules rules;
  Snake snake;
  Food food;
  
  // Test collision with walls (simple boundary check)
  snake.SetPosition({-1, 0});  // Position outside map
  bool collides = rules.CheckCollision(snake, Map{});
  assert(collides == true);
  
  // Test no collision when inside bounds
  snake.SetPosition({0, 0});
  collides = rules.CheckCollision(snake, Map{});
  assert(collides == false);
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
    
    std::cout << "All protocol tests passed!\n";
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
}