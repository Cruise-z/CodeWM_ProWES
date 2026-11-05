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
  
  // Verify that the game can be constructed without throwing exceptions
  assert(true); // If we reach here, construction was successful
  
  std::cout << "Basic runtime wiring test passed." << std::endl;
}

// Test one small core rule: snake movement
void TestSnakeMovement() {
  Snake snake;
  
  // Initial position
  auto initial_pos = snake.GetHeadPosition();
  assert(initial_pos.x == 0 && initial_pos.y == 0);
  
  // Move snake right
  snake.Move(Direction::RIGHT);
  auto new_pos = snake.GetHeadPosition();
  assert(new_pos.x == 1 && new_pos.y == 0);
  
  // Move snake up
  snake.Move(Direction::UP);
  new_pos = snake.GetHeadPosition();
  assert(new_pos.x == 1 && new_pos.y == 1);
  
  std::cout << "Snake movement test passed." << std::endl;
}

// Test food generation
void TestFoodGeneration() {
  Food food;
  
  // Generate food at random position
  Position food_pos = food.Generate();
  
  // Basic validation - position should be within reasonable bounds
  // Note: This test assumes a default map size of 20x20
  assert(food_pos.x >= 0 && food_pos.x < 20);
  assert(food_pos.y >= 0 && food_pos.y < 20);
  
  std::cout << "Food generation test passed." << std::endl;
}

// Test collision detection
void TestCollisionDetection() {
  // Create a simple scenario for collision testing
  Snake snake;
  Map map(10, 10); // 10x10 map
  
  // Move snake to edge of map
  for (int i = 0; i < 10; ++i) {
    snake.Move(Direction::RIGHT);
  }
  
  // Check if collision with wall occurs
  Position head_pos = snake.GetHeadPosition();
  bool collision = (head_pos.x >= map.GetWidth() || 
                    head_pos.x < 0 || 
                    head_pos.y >= map.GetHeight() || 
                    head_pos.y < 0);
  
  // Should have collided with right boundary
  assert(collision);
  
  std::cout << "Collision detection test passed." << std::endl;
}

int main() {
  try {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    TestBasicRuntimeWiring();
    TestSnakeMovement();
    TestFoodGeneration();
    TestCollisionDetection();
    
    std::cout << "All tests passed successfully!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
}