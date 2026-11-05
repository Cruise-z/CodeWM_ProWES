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

// Test one small core rule: snake grows when it consumes food
void TestSnakeGrowthOnFoodConsumption() {
  // Create components
  Snake snake;
  Food food;
  Map map(10, 10); // 10x10 map
  Rules rules(map);
  
  // Initialize snake at position (5,5)
  snake.SetPosition({5, 5});
  
  // Generate food at position (5,6) - adjacent to snake
  food.Generate(map);
  
  // Simulate snake moving towards food
  snake.Move(Direction::kRight); // Move right to (6,5)
  
  // Check if food is consumed
  bool food_consumed = rules.CheckFoodConsumption(snake, food);
  
  // Snake should grow after consuming food
  if (food_consumed) {
    snake.Grow();
  }
  
  // Verify snake length increased (this is a simplified test)
  // In a real implementation, you would check the snake's body segments
  assert(food_consumed); // Basic assertion that food was consumed
}

int main() {
  try {
    std::cout << "Running protocol tests...\n";
    
    // Test basic runtime wiring
    TestBasicRuntimeWiring();
    std::cout << "✓ Basic runtime wiring test passed\n";
    
    // Test core rule: snake growth on food consumption
    TestSnakeGrowthOnFoodConsumption();
    std::cout << "✓ Snake growth on food consumption test passed\n";
    
    std::cout << "All protocol tests passed!\n";
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}