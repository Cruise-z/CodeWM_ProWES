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
        // If we can create the game object without exception, 
        // the basic wiring is working
        std::cout << "Basic runtime wiring test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Basic runtime wiring test failed: " << e.what() << std::endl;
        throw;
    }
}

/**
 * @brief Test one small core rule: snake movement.
 * 
 * This test verifies that the snake can move in the basic directions
 * and maintains its position correctly after movement.
 */
void TestSnakeMovement() {
    try {
        Snake snake({10, 10});  // Start at position (10, 10)
        
        // Test moving right
        snake.move(Direction::RIGHT);
        auto position = snake.getPosition();
        assert(position.x == 11 && position.y == 10);
        
        // Test moving down
        snake.move(Direction::DOWN);
        position = snake.getPosition();
        assert(position.x == 11 && position.y == 11);
        
        // Test moving left
        snake.move(Direction::LEFT);
        position = snake.getPosition();
        assert(position.x == 10 && position.y == 11);
        
        // Test moving up
        snake.move(Direction::UP);
        position = snake.getPosition();
        assert(position.x == 10 && position.y == 10);
        
        std::cout << "Snake movement test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Snake movement test failed: " << e.what() << std::endl;
        throw;
    }
}

/**
 * @brief Main test function.
 * 
 * Entry point for running all tests. This function calls individual
 * test functions to validate the core functionality of the game.
 * 
 * @return int Exit status of the test suite.
 */
int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        TestBasicRuntimeWiring();
        TestSnakeMovement();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test suite failed with error: " << e.what() << std::endl;
        return 1;
    }
}