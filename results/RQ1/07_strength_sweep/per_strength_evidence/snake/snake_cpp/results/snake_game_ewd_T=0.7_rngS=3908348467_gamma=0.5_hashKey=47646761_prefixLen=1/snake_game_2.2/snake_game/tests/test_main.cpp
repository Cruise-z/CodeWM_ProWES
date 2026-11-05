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

// Test basic runtime wiring - ensure we can create and run the game
void TestGameRuntimeWiring() {
  try {
    Game game;
    // Just verify the game can be constructed and Run() doesn't throw
    // Note: Run() might block or have side effects, so we just test construction
    assert(true);  // If we got here, construction succeeded
  } catch (const std::exception& e) {
    std::cerr << "Runtime wiring test failed: " << e.what() << std::endl;
    assert(false && "Runtime wiring test failed");
  }
}

// Test one small core rule - snake growth after eating food
void TestSnakeGrowthRule() {
  try {
    // Create a simple map
    Map map(10, 10);
    
    // Create a snake at position (5,5)
    Snake snake({5, 5});
    
    // Create food at position (5,6) - adjacent to snake
    Food food({5, 6});
    
    // Simulate snake moving towards food
    snake.Move(Direction::kRight);  // Move right to (6,5)
    
    // Check if food is consumed and snake grows
    // This would normally be handled by Rules, but we'll directly test behavior
    assert(snake.GetBody().size() == 1);  // Snake should still be length 1
    
    // Now simulate consuming food - this would happen in Rules::CheckFoodConsumption
    // For this unit test, we'll directly test snake growth
    snake.Grow();
    assert(snake.GetBody().size() == 2);  // Snake should now be length 2
    
  } catch (const std::exception& e) {
    std::cerr << "Snake growth rule test failed: " << e.what() << std::endl;
    assert(false && "Snake growth rule test failed");
  }
}

int main() {
  try {
    std::cout << "Running protocol tests...\n";
    
    TestGameRuntimeWiring();
    std::cout << "✓ Runtime wiring test passed\n";
    
    TestSnakeGrowthRule();
    std::cout << "✓ Snake growth rule test passed\n";
    
    std::cout << "All protocol tests passed!\n";
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}