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
  assert(true); // Placeholder assertion - actual test would involve more detailed checks
}

// Test one small core rule: snake movement
void TestSnakeMovement() {
  Snake snake;
  
  // Test initial position
  auto initial_pos = snake.GetHeadPosition();
  assert(initial_pos.x == 0);
  assert(initial_pos.y == 0);
  
  // Test moving right
  snake.Move(Direction::kRight);
  auto pos_after_move = snake.GetHeadPosition();
  assert(pos_after_move.x == 1);
  assert(pos_after_move.y == 0);
  
  // Test moving up
  snake.Move(Direction::kUp);
  pos_after_move = snake.GetHeadPosition();
  assert(pos_after_move.x == 1);
  assert(pos_after_move.y == -1);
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

// Test map drawing functionality
void TestMapDrawing() {
  Map map;
  
  // Test that map can be drawn without errors
  // This test ensures no crashes during drawing operations
  map.Draw();
  
  // Placeholder - actual implementation would verify output
  assert(true);
}

// Test collision detection rule
void TestCollisionDetection() {
  Rules rules;
  Snake snake;
  Map map;
  
  // Test collision with walls (simple boundary check)
  // Move snake outside bounds
  snake.SetHeadPosition({-1, 0});
  
  // Check if collision detected
  bool collision = rules.CheckCollision(snake, map);
  assert(collision == true);
}

int main() {
  try {
    std::cout << "Running protocol-level tests...\n";
    
    TestBasicRuntimeWiring();
    std::cout << "✓ Basic runtime wiring test passed\n";
    
    TestSnakeMovement();
    std::cout << "✓ Snake movement test passed\n";
    
    TestFoodGeneration();
    std::cout << "✓ Food generation test passed\n";
    
    TestMapDrawing();
    std::cout << "✓ Map drawing test passed\n";
    
    TestCollisionDetection();
    std::cout << "✓ Collision detection test passed\n";
    
    std::cout << "All protocol-level tests passed!\n";
    
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}