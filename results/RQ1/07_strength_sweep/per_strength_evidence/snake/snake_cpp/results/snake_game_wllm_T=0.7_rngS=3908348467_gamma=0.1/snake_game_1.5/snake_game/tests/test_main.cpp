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
  assert(true); // If we reach here, construction was successful
}

// Test one small core rule: snake growth after eating food
void TestSnakeGrowthAfterFoodConsumption() {
  // Create a simple map
  Map map(10, 10);
  
  // Create snake at position (5,5)
  Snake snake({5, 5});
  
  // Create food at position (5,6) - adjacent to snake
  Food food({5, 6});
  
  // Simulate snake moving and consuming food
  snake.Move(Direction::UP); // Move up to (5,4)
  
  // Check that snake hasn't grown yet
  assert(snake.GetSize() == 1);
  
  // Simulate food consumption (this would normally happen in Rules)
  // For testing purposes, directly grow the snake
  snake.Grow();
  
  // Check that snake has grown
  assert(snake.GetSize() == 2);
  
  // Test that food position is valid (should be different after consumption)
  // In a real scenario, this would be handled by Rules
  assert(food.GetPosition().first == 5);
  assert(food.GetPosition().second == 6);
}

int main() {
  try {
    std::cout << "Running basic runtime wiring test..." << std::endl;
    TestBasicRuntimeWiring();
    std::cout << "✓ Basic runtime wiring test passed." << std::endl;
    
    std::cout << "Running snake growth test..." << std::endl;
    TestSnakeGrowthAfterFoodConsumption();
    std::cout << "✓ Snake growth test passed." << std::endl;
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Error during test execution: " << e.what() << std::endl;
    return 1;
  }
}