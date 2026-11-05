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
 * @brief Test basic runtime wiring of the game components.
 * 
 * This test verifies that the core game components can be instantiated
 * and that the basic game orchestration works without throwing exceptions.
 */
void TestBasicRuntimeWiring() {
  try {
    Game game;
    // If we get here without exception, basic wiring is working
    std::cout << "Basic runtime wiring test passed." << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Basic runtime wiring test failed: " << e.what() << std::endl;
    assert(false && "Basic runtime wiring test failed");
  }
}

/**
 * @brief Test a small core rule: snake collision detection.
 * 
 * This test specifically checks the collision detection logic in the Rules module
 * by creating a scenario where the snake collides with itself.
 */
void TestSnakeCollisionDetection() {
  try {
    // Create a simple map
    Map map(10, 10);
    
    // Create a snake at position (5,5) moving right
    Snake snake({5, 5}, Direction::RIGHT);
    
    // Move the snake once to create a body segment
    snake.Move();
    
    // Create rules instance
    Rules rules;
    
    // Check if collision occurs (snake hits itself)
    bool collision = rules.CheckCollision(snake, map);
    
    // Since snake has moved and now has a body, it should collide with itself
    assert(collision && "Snake should collide with itself after moving");
    
    std::cout << "Snake collision detection test passed." << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Snake collision detection test failed: " << e.what() << std::endl;
    assert(false && "Snake collision detection test failed");
  }
}

/**
 * @brief Main test function that runs all tests.
 * 
 * This function orchestrates the execution of all unit tests for the Snake game.
 * It ensures that both runtime wiring and core game rules are functioning correctly.
 */
int main() {
  try {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    // Test basic runtime wiring
    TestBasicRuntimeWiring();
    
    // Test core rule: collision detection
    TestSnakeCollisionDetection();
    
    std::cout << "All protocol-level tests passed!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test suite failed: " << e.what() << std::endl;
    return 1;
  }
}