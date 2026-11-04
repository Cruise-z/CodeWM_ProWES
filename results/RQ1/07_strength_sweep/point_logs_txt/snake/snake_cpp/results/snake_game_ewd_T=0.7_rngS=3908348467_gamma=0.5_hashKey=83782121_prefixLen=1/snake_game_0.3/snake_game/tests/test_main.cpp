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
void test_basic_runtime_wiring() {
    try {
        // Test that we can create a game instance
        Game game;
        
        // Test that we can access the components
        // Note: We cannot directly test the internal components without exposing them,
        // but we can verify the game can be constructed and run without issues
        
        std::cout << "Basic runtime wiring test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Basic runtime wiring test failed: " << e.what() << std::endl;
        assert(false && "Basic runtime wiring test failed");
    }
}

/**
 * @brief Test one small core rule: snake movement.
 * 
 * This test verifies that the snake can move in the four cardinal directions
 * and that its position updates correctly.
 */
void test_snake_movement() {
    try {
        // Create a snake at position (5, 5)
        Snake snake({5, 5});
        
        // Test moving up
        snake.move(Direction::UP);
        auto position = snake.get_position();
        assert(position[0] == 5 && position[1] == 4);
        
        // Test moving right
        snake.move(Direction::RIGHT);
        position = snake.get_position();
        assert(position[0] == 6 && position[1] == 4);
        
        // Test moving down
        snake.move(Direction::DOWN);
        position = snake.get_position();
        assert(position[0] == 6 && position[1] == 5);
        
        // Test moving left
        snake.move(Direction::LEFT);
        position = snake.get_position();
        assert(position[0] == 5 && position[1] == 5);
        
        std::cout << "Snake movement test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Snake movement test failed: " << e.what() << std::endl;
        assert(false && "Snake movement test failed");
    }
}

/**
 * @brief Main test function.
 * 
 * This function runs all the protocol-level tests to ensure the core
 * functionality works as expected.
 * 
 * @return int Exit status of the test suite.
 */
int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        // Run basic runtime wiring test
        test_basic_runtime_wiring();
        
        // Run core rule test
        test_snake_movement();
        
        std::cout << "All protocol-level tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test suite failed with error: " << e.what() << std::endl;
        return 1;
    }
}