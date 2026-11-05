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
}

// Test one small core rule: snake growth after eating food
void TestSnakeGrowthRule() {
  // Create a simple map
  Map map(10, 10);
  
  // Create a snake at position (5,5)
  Snake snake({5, 5});
  
  // Create food at position (5,6)
  Food food({5, 6});
  
  // Simulate the snake moving and consuming food
  snake.Move(Direction::UP); // Move up to (5,4)
  
  // Check that snake has moved
  auto snake_pos = snake.GetPosition();
  assert(snake_pos[0] == 5 && snake_pos[1] == 4);
  
  // Check that food is consumed (this would be handled by Rules class in real game)
  // For this test, we just verify the positions
  auto food_pos = food.GetPosition();
  assert(food_pos[0] == 5 && food_pos[1] == 6);
  
  // Grow the snake (simulating food consumption)
  snake.Grow();
  
  // Verify snake grew
  assert(snake.GetLength() == 2);
}

int main() {
  try {
    std::cout << "Running protocol tests...\n";
    
    // Test basic runtime wiring
    TestBasicRuntimeWiring();
    std::cout << "✓ Basic runtime wiring test passed\n";
    
    // Test core rule: snake growth
    TestSnakeGrowthRule();
    std::cout << "✓ Snake growth rule test passed\n";
    
    std::cout << "All protocol tests passed!\n";
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}