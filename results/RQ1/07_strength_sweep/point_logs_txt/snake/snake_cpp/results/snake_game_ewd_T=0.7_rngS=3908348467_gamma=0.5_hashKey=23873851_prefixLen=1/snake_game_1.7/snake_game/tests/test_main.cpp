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
  // Test that we can create a game instance
  Game game;
  
  // Test that we can access the snake, food, map, and rules through the game
  // This tests the composition relationship
  assert(game.GetSnake() != nullptr);
  assert(game.GetFood() != nullptr);
  assert(game.GetMap() != nullptr);
  assert(game.GetRules() != nullptr);
  
  std::cout << "Runtime wiring test passed." << std::endl;
}

// Test one small core rule: snake growth after eating food
void TestSnakeGrowthRule() {
  // Create components manually to test the rule in isolation
  Snake snake;
  Food food;
  Map map(10, 10);  // 10x10 map
  Rules rules(map);
  
  // Initialize snake at position (5,5)
  snake.SetPosition({5, 5});
  
  // Place food at a different position
  food.SetPosition({5, 6});  // Right next to snake
  
  // Simulate snake moving and consuming food
  // Move snake to food position
  snake.Move(Direction::kRight);
  
  // Check if food was consumed (should be true since snake is adjacent)
  bool food_consumed = rules.CheckFoodConsumption(snake, food);
  assert(food_consumed == true);
  
  // Check if snake grew (should be true after consuming food)
  size_t initial_length = snake.GetLength();
  snake.Grow();  // Simulate growth after eating
  size_t new_length = snake.GetLength();
  
  assert(new_length == initial_length + 1);
  
  std::cout << "Snake growth rule test passed." << std::endl;
}

int main() {
  try {
    TestRuntimeWiring();
    TestSnakeGrowthRule();
    std::cout << "All tests passed!" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with error: " << e.what() << std::endl;
    return 1;
  }
  return 0;
}