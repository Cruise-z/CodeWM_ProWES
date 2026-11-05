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
void TestRuntimeWiring() {
    try {
        // Test that we can create a Game object
        Game game;
        
        // Test that we can create a Snake object
        Snake snake;
        
        // Test that we can create a Food object
        Food food;
        
        // Test that we can create a Map object
        Map map;
        
        // Test that we can create a Rules object
        Rules rules;
        
        std::cout << "Runtime wiring test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Runtime wiring test failed: " << e.what() << std::endl;
        throw;
    }
}

/**
 * @brief Test one small core rule: snake movement.
 * 
 * This test verifies that the snake can move in the expected direction
 * and that its position updates correctly.
 */
void TestSnakeMovement() {
    try {
        // Create a snake at the origin
        Snake snake({0, 0});
        
        // Move the snake right
        snake.Move(Direction::RIGHT);
        
        // Verify the snake's new position
        auto position = snake.GetPosition();
        assert(position.x == 1 && position.y == 0);
        
        // Move the snake up
        snake.Move(Direction::UP);
        
        // Verify the snake's new position
        position = snake.GetPosition();
        assert(position.x == 1 && position.y == 1);
        
        std::cout << "Snake movement test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Snake movement test failed: " << e.what() << std::endl;
        throw;
    }
}

/**
 * @brief Main test entry point.
 * 
 * This function runs all the tests for the core functionality.
 * 
 * @return int Exit status of the tests.
 */
int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        // Test basic runtime wiring
        TestRuntimeWiring();
        
        // Test one small core rule
        TestSnakeMovement();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}