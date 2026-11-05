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
 * This test ensures that the core components can be instantiated and
 * their basic methods can be called without throwing exceptions.
 */
void test_basic_runtime_wiring() {
    // Test that we can create instances of all core classes
    Game game;
    Snake snake;
    Food food;
    Map map;
    Rules rules;

    // Test basic method calls don't throw
    snake.move();
    food.generate();
    map.draw();
    rules.check_collision();
    rules.check_food_consumption();
    rules.update_game_state();
}

/**
 * @brief Test one small core rule: snake movement updates position.
 * 
 * This test verifies that when a snake moves, its position changes
 * as expected, which is a fundamental part of the game logic.
 */
void test_snake_movement_rule() {
    Snake snake;
    
    // Get initial position
    auto initial_position = snake.get_position();
    
    // Move the snake
    snake.move();
    
    // Check that position has changed
    auto new_position = snake.get_position();
    assert(initial_position != new_position && "Snake position should change after moving");
}

/**
 * @brief Main test function that runs all tests.
 * 
 * This function orchestrates the execution of all unit tests for the
 * Snake game implementation.
 * 
 * @return int Exit status of the test suite
 */
int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        // Test basic runtime wiring
        test_basic_runtime_wiring();
        std::cout << "✓ Basic runtime wiring test passed\n";
        
        // Test core rule
        test_snake_movement_rule();
        std::cout << "✓ Snake movement rule test passed\n";
        
        std::cout << "All tests passed!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}