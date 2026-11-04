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
 * @brief Test one small core rule: snake movement.
 * 
 * This test verifies that the snake can move in the game world
 * according to basic movement rules.
 */
void TestSnakeMovement() {
  try {
    Snake snake;
    // Test initial position
    auto initial_pos = snake.GetPosition();
    assert(initial_pos.size() == 1);
    assert(initial_pos[0].first == 10);
    assert(initial_pos[0].second == 10);
    
    // Move snake
    snake.Move(Direction::UP);
    
    // Check new position
    auto new_pos = snake.GetPosition();
    assert(new_pos.size() == 1);
    assert(new_pos[0].first == 10);
    assert(new_pos[0].second == 9);  // Moved up one step
    
    std::cout << "Snake movement test passed." << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Snake movement test failed: " << e.what() << std::endl;
    assert(false && "Snake movement test failed");
  }
}

/**
 * @brief Main test function for protocol compliance.
 * 
 * This function runs all protocol-compliant tests to ensure
 * the core functionality works as expected.
 * 
 * @return int Exit status of the test suite.
 */
int main() {
  try {
    TestBasicRuntimeWiring();
    TestSnakeMovement();
    
    std::cout << "All protocol tests passed!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test suite failed: " << e.what() << std::endl;
    return 1;
  }
}