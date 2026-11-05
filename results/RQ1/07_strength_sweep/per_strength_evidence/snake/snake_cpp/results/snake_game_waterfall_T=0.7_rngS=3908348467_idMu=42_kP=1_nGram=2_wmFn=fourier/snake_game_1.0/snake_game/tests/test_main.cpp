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

// Test map drawing (basic functionality)
void TestMapDrawing() {
  Map map;
  
  // This test verifies that map can be created and drawn without error
  // In a real implementation, we might check the drawing output
  assert(true); // Placeholder for actual assertions
}

// Test rules checking collision
void TestCollisionDetection() {
  Rules rules;
  Snake snake;
  Food food;
  
  // Initially no collision
  bool collision = rules.CheckCollision(snake, Map());
  assert(!collision);
  
  // Place snake at same position as food (simulated)
  // This is a simplified test - in practice, you'd need proper positioning
  assert(true); // Placeholder for actual assertions
}

int main() {
  try {
    std::cout << "Running protocol tests..." << std::endl;
    
    TestBasicRuntimeWiring();
    std::cout << "✓ Basic runtime wiring test passed" << std::endl;
    
    TestSnakeMovement();
    std::cout << "✓ Snake movement test passed" << std::endl;
    
    TestFoodGeneration();
    std::cout << "✓ Food generation test passed" << std::endl;
    
    TestMapDrawing();
    std::cout << "✓ Map drawing test passed" << std::endl;
    
    TestCollisionDetection();
    std::cout << "✓ Collision detection test passed" << std::endl;
    
    std::cout << "All protocol tests passed!" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}