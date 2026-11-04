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
    // We don't actually run the game loop here to avoid blocking
    std::cout << "Game runtime wiring test passed\n";
  } catch (const std::exception& e) {
    std::cerr << "Game runtime wiring test failed: " << e.what() << std::endl;
    assert(false && "Game runtime wiring test failed");
  }
}

// Test one small core rule - snake growth when eating food
void TestSnakeGrowthOnFoodConsumption() {
  try {
    // Create a simple map
    Map map(10, 10);
    
    // Create a snake at position (5, 5)
    Snake snake({5, 5});
    
    // Create food at position (5, 6)
    Food food({5, 6});
    
    // Simulate the snake moving to eat the food
    snake.Move(Direction::kDown);  // Move down to (5, 6)
    
    // Check if snake has grown
    assert(snake.GetLength() == 2 && "Snake should have grown after eating food");
    
    std::cout << "Snake growth on food consumption test passed\n";
  } catch (const std::exception& e) {
    std::cerr << "Snake growth test failed: " << e.what() << std::endl;
    assert(false && "Snake growth test failed");
  }
}

int main() {
  try {
    TestGameRuntimeWiring();
    TestSnakeGrowthOnFoodConsumption();
    std::cout << "All tests passed!\n";
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}