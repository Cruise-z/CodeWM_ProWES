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
void test_basic_runtime_wiring() {
    try {
        Game game;
        // If we can instantiate the game without exception, 
        // the basic wiring is working
        std::cout << "Basic runtime wiring test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Basic runtime wiring test failed: " << e.what() << std::endl;
        throw;
    }
}

/**
 * @brief Tests a small core rule: snake movement.
 * 
 * This test creates a snake and moves it, verifying that its position
 * updates correctly.
 */
void test_snake_movement() {
    try {
        Snake snake({1, 1});  // Start at position (1,1)
        
        // Move right
        snake.move(Direction::RIGHT);
        auto pos = snake.get_position();
        assert(pos[0] == 2 && pos[1] == 1);
        
        // Move up
        snake.move(Direction::UP);
        pos = snake.get_position();
        assert(pos[0] == 2 && pos[1] == 0);
        
        // Move left
        snake.move(Direction::LEFT);
        pos = snake.get_position();
        assert(pos[0] == 1 && pos[1] == 0);
        
        // Move down
        snake.move(Direction::DOWN);
        pos = snake.get_position();
        assert(pos[0] == 1 && pos[1] == 1);
        
        std::cout << "Snake movement test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Snake movement test failed: " << e.what() << std::endl;
        throw;
    }
}

/**
 * @brief Main test function for protocol compliance.
 * 
 * This function runs all the protocol-compliant tests to ensure
 * the core functionality works as expected.
 * 
 * @return int Exit status of the test suite
 */
int main() {
    try {
        test_basic_runtime_wiring();
        test_snake_movement();
        std::cout << "All protocol tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test suite failed with error: " << e.what() << std::endl;
        return 1;
    }
}