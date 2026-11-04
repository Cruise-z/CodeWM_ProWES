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

/**
 * @brief Test basic runtime wiring by creating objects and calling methods.
 * 
 * This test verifies that the core components can be instantiated and
 * that basic method calls work without throwing exceptions.
 */
void TestBasicRuntimeWiring() {
  // Test that we can create all core components
  Game game;
  Snake snake;
  Food food;
  Map map;
  Rules rules;

  // Test that basic methods can be called without throwing
  snake.Move();
  food.Generate();
  map.Draw();
  rules.CheckCollision();
  rules.CheckFoodConsumption();
  rules.UpdateGameState();
}

/**
 * @brief Test one small core rule: snake growth after eating food.
 * 
 * This test validates that when the snake consumes food, its length increases.
 */
void TestSnakeGrowthRule() {
  // Create a simple snake at position (0,0)
  Snake snake;
  
  // Simulate the snake consuming food
  // In a real scenario, this would be handled by the game loop
  // For testing purposes, we directly call grow
  const size_t initial_length = snake.GetLength();  // Assuming we have a GetLength method
  snake.Grow();  // This should increase the snake's length
  
  // Verify that the snake grew
  assert(snake.GetLength() == initial_length + 1);
}

/**
 * @brief Main test function that runs all tests.
 * 
 * This function orchestrates the execution of all unit tests for the Snake game.
 * It ensures that the basic runtime wiring works and that core game rules are functional.
 * 
 * @return int Exit code indicating success (0) or failure (1).
 */
int main() {
  try {
    std::cout << "Running basic runtime wiring test..." << std::endl;
    TestBasicRuntimeWiring();
    std::cout << "Basic runtime wiring test passed!" << std::endl;
    
    std::cout << "Running snake growth rule test..." << std::endl;
    TestSnakeGrowthRule();
    std::cout << "Snake growth rule test passed!" << std::endl;
    
    std::cout << "All tests passed successfully!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
}