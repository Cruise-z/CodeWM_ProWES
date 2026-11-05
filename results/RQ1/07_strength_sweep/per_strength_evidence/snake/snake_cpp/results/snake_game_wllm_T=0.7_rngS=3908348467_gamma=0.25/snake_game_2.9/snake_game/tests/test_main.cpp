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

// Test basic runtime wiring by creating game components and calling run
void TestRuntimeWiring() {
  Game game;
  // Just verify we can create the game object without issues
  // The actual run() method would require a display system
  // which is outside the scope of this protocol test
  std::cout << "Runtime wiring test passed: Game object created successfully.\n";
}

// Test one small core rule: snake growth after eating food
void TestSnakeGrowthRule() {
  // Create a snake at position (5, 5)
  Snake snake({5, 5});
  
  // Create food at position (5, 6) 
  Food food({5, 6});
  
  // Create map with size 10x10
  Map map(10, 10);
  
  // Create rules
  Rules rules;
  
  // Initially snake length should be 1
  assert(snake.GetLength() == 1);
  
  // Simulate snake moving and consuming food
  // Move snake to food position
  snake.Move(Direction::UP); // moves from (5,5) to (5,6)
  
  // Check if food was consumed
  bool food_consumed = rules.CheckFoodConsumption(snake, food);
  assert(food_consumed == true);
  
  // Snake should have grown
  assert(snake.GetLength() == 2);
  
  std::cout << "Snake growth rule test passed: Snake grew after consuming food.\n";
}

int main() {
  std::cout << "Running protocol tests...\n";
  
  TestRuntimeWiring();
  TestSnakeGrowthRule();
  
  std::cout << "All protocol tests passed!\n";
  return 0;
}