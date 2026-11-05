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
    // Just verify we can construct the game without throwing
    assert(true);  // If we reach here, construction succeeded
  } catch (const std::exception& e) {
    std::cerr << "Runtime wiring test failed: " << e.what() << std::endl;
    assert(false && "Runtime wiring test failed");
  }
}

// Test one small core rule - check that snake grows when it consumes food
void TestSnakeGrowthOnFoodConsumption() {
  try {
    // Create a simple map
    Map map(10, 10);
    
    // Create a snake at position (5,5)
    Snake snake({5, 5});
    
    // Create food at position (5,6)
    Food food({5, 6});
    
    // Create rules
    Rules rules;
    
    // Simulate snake moving and consuming food
    // Move snake to food position
    snake.Move(Direction::kRight);  // From (5,5) to (5,6)
    
    // Check if food is consumed
    bool food_consumed = rules.CheckFoodConsumption(snake, food);
    
    // Snake should grow after consuming food
    assert(food_consumed == true);
    
    // Verify snake length increased
    assert(snake.GetLength() == 2);
    
  } catch (const std::exception& e) {
    std::cerr << "Core rule test failed: " << e.what() << std::endl;
    assert(false && "Core rule test failed");
  }
}

int main() {
  try {
    std::cout << "Running protocol tests..." << std::endl;
    
    TestGameRuntimeWiring();
    std::cout << "✓ Runtime wiring test passed" << std::endl;
    
    TestSnakeGrowthOnFoodConsumption();
    std::cout << "✓ Core rule test passed" << std::endl;
    
    std::cout << "All tests passed!" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Test execution failed: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}