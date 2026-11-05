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
 * This test verifies that the game rules correctly detect when the snake
 * collides with itself.
 */
void TestSnakeCollisionDetection() {
  try {
    // Create a simple map
    Map map(10, 10);
    
    // Create a snake at position (5,5)
    Snake snake({5, 5});
    
    // Move the snake to (6,5)
    snake.Move(Direction::RIGHT);
    
    // Move the snake back to (5,5) - this should cause self-collision
    snake.Move(Direction::LEFT);
    
    // Create rules instance
    Rules rules;
    
    // Check if collision occurs
    bool collision = rules.CheckCollision(snake, map);
    
    assert(collision && "Self-collision should be detected");
    
    std::cout << "Snake collision detection test passed." << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Snake collision detection test failed: " << e.what() << std::endl;
    assert(false && "Snake collision detection test failed");
  }
}

/**
 * @brief Main test function for protocol compliance.
 * 
 * This function runs all protocol-compliant tests to ensure the
 * implementation meets the specified requirements.
 * 
 * @return int Exit status of the test suite
 */
int main() {
  try {
    std::cout << "Running protocol compliance tests..." << std::endl;
    
    // Test basic runtime wiring
    TestBasicRuntimeWiring();
    
    // Test core rule: collision detection
    TestSnakeCollisionDetection();
    
    std::cout << "All protocol compliance tests passed!" << std::endl;
    
  } catch (const std::exception& e) {
    std::cerr << "Test suite failed with error: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}