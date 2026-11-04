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
void test_runtime_wiring() {
    try {
        Game game;
        // If we get here without exception, the wiring is working
        std::cout << "Runtime wiring test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Runtime wiring test failed: " << e.what() << std::endl;
        assert(false);
    }
}

/**
 * @brief Test a small core rule: snake movement.
 * 
 * This test verifies that the snake can move in the basic directions
 * and that its position updates correctly.
 */
void test_snake_movement() {
    try {
        Snake snake({10, 10});  // Start at position (10, 10)
        
        // Test moving right
        snake.move(Direction::RIGHT);
        auto pos = snake.get_position();
        assert(pos[0] == 11 && pos[1] == 10);
        
        // Test moving down
        snake.move(Direction::DOWN);
        pos = snake.get_position();
        assert(pos[0] == 11 && pos[1] == 11);
        
        // Test moving left
        snake.move(Direction::LEFT);
        pos = snake.get_position();
        assert(pos[0] == 10 && pos[1] == 11);
        
        // Test moving up
        snake.move(Direction::UP);
        pos = snake.get_position();
        assert(pos[0] == 10 && pos[1] == 10);
        
        std::cout << "Snake movement test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Snake movement test failed: " << e.what() << std::endl;
        assert(false);
    }
}

/**
 * @brief Main test function to run all tests.
 * 
 * This function runs all the protocol-level tests to ensure
 * the basic functionality works as expected.
 * 
 * @return int Exit status of the test suite.
 */
int main() {
    try {
        test_runtime_wiring();
        test_snake_movement();
        std::cout << "All tests passed!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test suite failed: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}