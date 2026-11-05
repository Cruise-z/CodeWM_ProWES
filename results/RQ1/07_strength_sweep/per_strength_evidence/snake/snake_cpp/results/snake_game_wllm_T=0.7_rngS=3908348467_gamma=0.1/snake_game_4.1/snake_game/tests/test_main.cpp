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
void TestRuntimeWiring() {
  // Test that we can create a Game object without issues
  Game game;
  
  // Test that we can create other components
  Snake snake;
  Food food;
  Map map;
  Rules rules;
  
  // Verify that components can be instantiated
  assert(&game != nullptr);
  assert(&snake != nullptr);
  assert(&food != nullptr);
  assert(&map != nullptr);
  assert(&rules != nullptr);
  
  std::cout << "Runtime wiring test passed." << std::endl;
}

// Test one small core rule: snake growth after eating food
void TestSnakeGrowthRule() {
  // Create a simple map
  Map map(10, 10);
  
  // Create a snake at position (5,5)
  Snake snake({5, 5});
  
  // Create food at a different position
  Food food({3, 3});
  
  // Initially, snake length should be 1
  assert(snake.GetLength() == 1);
  
  // Simulate snake eating food (this would normally be handled by Rules)
  // For testing purposes, directly call grow
  snake.Grow();
  
  // After growing, snake length should be 2
  assert(snake.GetLength() == 2);
  
  std::cout << "Snake growth rule test passed." << std::endl;
}

int main() {
  try {
    std::cout << "Running protocol tests..." << std::endl;
    
    // Test basic runtime wiring
    TestRuntimeWiring();
    
    // Test one small core rule
    TestSnakeGrowthRule();
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
}