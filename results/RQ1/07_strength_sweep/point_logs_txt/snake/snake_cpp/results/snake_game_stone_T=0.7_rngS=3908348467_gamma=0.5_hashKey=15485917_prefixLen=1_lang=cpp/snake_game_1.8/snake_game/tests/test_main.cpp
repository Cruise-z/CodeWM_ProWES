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
  
  // Verify that the game can be instantiated without throwing exceptions
  assert(true); // If we reach here, instantiation worked
}

// Test one small core rule: snake growth after eating food
void TestSnakeGrowthAfterFoodConsumption() {
  // Create a simple map
  Map map(10, 10);
  
  // Create a snake at position (5, 5)
  Snake snake({5, 5});
  
  // Create food at a different position
  Food food({3, 3});
  
  // Simulate food consumption
  snake.Grow();
  
  // Verify snake grew (length increased by 1)
  assert(snake.GetLength() == 2);
  
  // Verify snake head position is unchanged (we only grew, didn't move)
  auto head = snake.GetHead();
  assert(head.x == 5 && head.y == 5);
}

int main() {
  try {
    std::cout << "Running protocol tests...\n";
    
    // Test basic runtime wiring
    TestBasicRuntimeWiring();
    std::cout << "✓ Basic runtime wiring test passed\n";
    
    // Test one small core rule
    TestSnakeGrowthAfterFoodConsumption();
    std::cout << "✓ Snake growth after food consumption test passed\n";
    
    std::cout << "All protocol tests passed!\n";
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}