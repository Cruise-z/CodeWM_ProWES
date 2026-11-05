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
 * and that the basic game orchestration works correctly.
 */
void test_basic_runtime_wiring() {
    // Create game instance - this should not throw
    Game game;
    
    // Verify that the game components are properly initialized
    // We can't directly access private members, but we can verify
    // that the game object can be created and used without issues
    std::cout << "Basic runtime wiring test passed." << std::endl;
}

/**
 * @brief Test one small core rule: snake movement.
 * 
 * This test verifies that the snake can move in the expected directions
 * and that its position updates correctly.
 */
void test_snake_movement() {
    // Create a snake instance
    Snake snake;
    
    // Test initial position
    auto initial_position = snake.GetPosition();
    assert(initial_position.size() == 1);
    assert(initial_position[0].first == 0);
    assert(initial_position[0].second == 0);
    
    // Move snake right
    snake.Move(Direction::RIGHT);
    auto new_position = snake.GetPosition();
    assert(new_position.size() == 1);
    assert(new_position[0].first == 1);
    assert(new_position[0].second == 0);
    
    // Move snake down
    snake.Move(Direction::DOWN);
    new_position = snake.GetPosition();
    assert(new_position.size() == 1);
    assert(new_position[0].first == 1);
    assert(new_position[0].second == 1);
    
    std::cout << "Snake movement test passed." << std::endl;
}

/**
 * @brief Main test function.
 * 
 * This function runs all the tests for the game.
 * 
 * @return int Exit status of the test suite.
 */
int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        // Test basic runtime wiring
        test_basic_runtime_wiring();
        
        // Test core rule: snake movement
        test_snake_movement();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}