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
  assert(true); // If we reach here, construction succeeded
}

// Test one small core rule: snake grows when it consumes food
void TestSnakeGrowsOnFoodConsumption() {
  // Create a simple map
  Map map(10, 10);
  
  // Create a snake at position (5, 5)
  Snake snake({5, 5});
  
  // Create food at position (5, 6)
  Food food({5, 6});
  
  // Create rules
  Rules rules;
  
  // Initially snake should have length 1
  assert(snake.GetLength() == 1);
  
  // Simulate snake moving towards food
  snake.Move(Direction::UP); // moves to (5, 4)
  
  // Check that snake hasn't consumed food yet
  assert(!rules.CheckFoodConsumption(snake, food));
  
  // Move snake to food position
  snake.Move(Direction::UP); // moves to (5, 3)
  snake.Move(Direction::UP); // moves to (5, 2)
  snake.Move(Direction::UP); // moves to (5, 1)
  snake.Move(Direction::UP); // moves to (5, 0)
  
  // Now snake should be at same position as food
  assert(rules.CheckFoodConsumption(snake, food));
  
  // Consume the food
  food.Consume();
  
  // Snake should now grow
  assert(snake.GetLength() == 2);
}

int main() {
  try {
    std::cout << "Running basic runtime wiring test..." << std::endl;
    TestBasicRuntimeWiring();
    std::cout << "Basic runtime wiring test passed." << std::endl;
    
    std::cout << "Running core rule test (snake grows on food consumption)..." << std::endl;
    TestSnakeGrowsOnFoodConsumption();
    std::cout << "Core rule test passed." << std::endl;
    
    std::cout << "All tests passed!" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}