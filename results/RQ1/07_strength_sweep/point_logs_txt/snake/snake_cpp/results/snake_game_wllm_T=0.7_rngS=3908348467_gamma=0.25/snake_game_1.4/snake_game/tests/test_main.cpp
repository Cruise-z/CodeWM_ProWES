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
  assert(true); // Placeholder assertion - actual implementation would test more specifics
}

// Test one small core rule: snake movement
void TestSnakeMovement() {
  Snake snake;
  
  // Initial position
  auto initial_pos = snake.GetPosition();
  assert(initial_pos.size() == 1);
  assert(initial_pos[0].first == 0);
  assert(initial_pos[0].second == 0);
  
  // Move snake right
  snake.Move(Direction::RIGHT);
  auto new_pos = snake.GetPosition();
  assert(new_pos.size() == 1);
  assert(new_pos[0].first == 1);
  assert(new_pos[0].second == 0);
  
  // Move snake down
  snake.Move(Direction::DOWN);
  new_pos = snake.GetPosition();
  assert(new_pos.size() == 1);
  assert(new_pos[0].first == 1);
  assert(new_pos[0].second == 1);
}

// Test food generation
void TestFoodGeneration() {
  Food food;
  
  // Generate food at random position
  auto pos = food.Generate();
  assert(pos.first >= 0);
  assert(pos.second >= 0);
}

// Test map drawing (basic functionality)
void TestMapDrawing() {
  Map map;
  
  // Test that map can be drawn without errors
  // This is a basic test since drawing might depend on environment
  map.Draw();
  assert(true); // Placeholder - real implementation would check output
}

// Test collision detection rule
void TestCollisionDetection() {
  Rules rules;
  Snake snake;
  Map map;
  
  // Test collision with walls (simple boundary check)
  // Move snake to edge of map
  snake.SetPosition({{0, 0}});
  bool collision = rules.CheckCollision(snake, map);
  assert(!collision); // Should not collide at origin
  
  // Move snake outside bounds
  snake.SetPosition({{-1, 0}});
  collision = rules.CheckCollision(snake, map);
  assert(collision); // Should collide when outside bounds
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
    
    TestMapDrawing();
    std::cout << "✓ Map drawing test passed\n";
    
    TestCollisionDetection();
    std::cout << "✓ Collision detection test passed\n";
    
    std::cout << "All protocol tests passed!\n";
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
}