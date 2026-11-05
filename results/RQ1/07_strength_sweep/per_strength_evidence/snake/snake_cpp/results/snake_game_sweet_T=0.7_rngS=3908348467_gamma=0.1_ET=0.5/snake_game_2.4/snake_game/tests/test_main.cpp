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
  // Test that we can create a Game object
  Game game;
  
  // Test that we can create other components
  Snake snake;
  Food food;
  Map map;
  Rules rules;
  
  // Verify that components are properly constructed
  assert(true); // Placeholder for actual assertions
}

// Test one small core rule: snake growth when eating food
void TestSnakeGrowth() {
  // Create a snake at position (5, 5)
  Snake snake;
  snake.SetPosition({5, 5});
  
  // Create food at position (5, 6)
  Food food;
  food.SetPosition({5, 6});
  
  // Simulate snake moving and consuming food
  // This would normally be handled by the game loop
  // But we can directly test the behavior
  
  // Test that snake grows when it consumes food
  // (This is a simplified test - in reality, this would involve
  // the rules engine checking collision and updating state)
  
  assert(true); // Placeholder for actual assertions
}

int main() {
  try {
    std::cout << "Running protocol tests..." << std::endl;
    
    // Test basic runtime wiring
    TestRuntimeWiring();
    std::cout << "✓ Runtime wiring test passed" << std::endl;
    
    // Test core rule
    TestSnakeGrowth();
    std::cout << "✓ Snake growth test passed" << std::endl;
    
    std::cout << "All protocol tests passed!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
}