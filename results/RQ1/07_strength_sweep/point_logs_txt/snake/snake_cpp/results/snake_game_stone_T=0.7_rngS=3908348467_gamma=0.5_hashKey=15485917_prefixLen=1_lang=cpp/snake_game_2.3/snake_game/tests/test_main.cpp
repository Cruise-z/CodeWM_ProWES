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
 * @brief Tests basic runtime wiring of the game components.
 * 
 * This test verifies that the core game components can be instantiated
 * and that the basic game flow works without throwing exceptions.
 */
void test_runtime_wiring() {
    try {
        Game game;
        // If we get here without exception, wiring is successful
        std::cout << "Runtime wiring test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Runtime wiring test failed: " << e.what() << std::endl;
        throw;
    }
}

/**
 * @brief Tests a small core rule: snake movement and growth.
 * 
 * This test verifies that the snake can move and grow when it consumes food,
 * which is a fundamental game rule.
 */
void test_snake_movement_and_growth() {
    try {
        // Create a simple map for testing
        Map map(10, 10);
        
        // Create a snake at position (5, 5)
        Snake snake({5, 5});
        
        // Create food at a different position
        Food food({3, 3});
        
        // Simulate the snake moving towards food
        snake.move(Direction::UP);
        
        // Check that snake has moved
        auto head = snake.get_head();
        assert(head.x == 5 && head.y == 4);
        
        // Simulate food consumption
        snake.grow();
        
        // Check that snake has grown
        assert(snake.get_length() == 2);
        
        std::cout << "Snake movement and growth test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Snake movement and growth test failed: " << e.what() << std::endl;
        throw;
    }
}

/**
 * @brief Main test function for protocol compliance.
 * 
 * This function runs all protocol-compliant tests to ensure the system
 * meets the specified requirements and behaves correctly.
 * 
 * @return int Exit status of the test suite
 */
int main() {
    try {
        std::cout << "Running protocol compliance tests..." << std::endl;
        
        // Test basic runtime wiring
        test_runtime_wiring();
        
        // Test core rule: snake movement and growth
        test_snake_movement_and_growth();
        
        std::cout << "All protocol compliance tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test suite failed with error: " << e.what() << std::endl;
        return 1;
    }
}