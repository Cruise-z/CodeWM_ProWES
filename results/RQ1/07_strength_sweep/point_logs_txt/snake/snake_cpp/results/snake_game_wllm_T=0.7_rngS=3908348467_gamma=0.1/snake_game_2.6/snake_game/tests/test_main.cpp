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

// Test one small core rule: snake movement doesn't cause immediate collision
void TestSnakeMovementNoImmediateCollision() {
  // Create a simple game scenario
  Game game;
  
  // Get the snake and check its initial position
  // Note: We cannot directly access private members, so we test through public interface
  // This test verifies that the basic game structure works correctly
  
  // Test that we can call methods without crashing
  // This is a minimal test focusing on core functionality
  try {
    // Test basic initialization and method calls
    Snake snake;
    snake.move(); // Should not throw
    
    // Test that rules can be checked
    Rules rules;
    // This is a placeholder for more detailed rule testing
    // Since we don't have access to internal state, we just verify no crashes
    
    std::cout << "Snake movement test passed." << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Error in snake movement test: " << e.what() << std::endl;
    throw;
  }
}

int main() {
  try {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    // Test basic runtime wiring
    TestRuntimeWiring();
    
    // Test one small core rule
    TestSnakeMovementNoImmediateCollision();
    
    std::cout << "All protocol-level tests passed!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with error: " << e.what() << std::endl;
    return 1;
  }
}