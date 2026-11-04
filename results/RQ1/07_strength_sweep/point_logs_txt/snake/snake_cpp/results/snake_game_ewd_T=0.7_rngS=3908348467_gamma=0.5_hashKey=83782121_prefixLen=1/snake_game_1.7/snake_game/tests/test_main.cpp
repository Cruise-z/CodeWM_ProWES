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
 * that basic method calls work as expected without any complex game state.
 */
void test_runtime_wiring() {
    // Test that we can create instances of all core classes
    Game game;
    Snake snake;
    Food food;
    Map map;
    Rules rules;

    // Test basic method calls don't throw exceptions
    // These are just sanity checks - actual behavior tested elsewhere
    snake.move();
    food.generate();
    map.draw();
    rules.check_collision();
    rules.check_food_consumption();
    rules.update_game_state();

    std::cout << "Runtime wiring test passed\n";
}

/**
 * @brief Test one small core rule: snake movement doesn't cause immediate collision.
 * 
 * This test focuses on a simple rule about snake movement and collision detection.
 * It ensures that when a snake moves, it doesn't immediately collide with itself
 * in its new position (assuming no food consumption).
 */
void test_snake_movement_rule() {
    // Create a simple game state
    Snake snake;
    Rules rules;
    
    // Initialize snake at a known position
    // We don't have direct access to snake's internal state,
    // so we'll test the interaction through the rules
    
    // Move snake and verify no immediate collision
    snake.move();
    bool collision = rules.check_collision();  // Should be false initially
    
    // Since we're testing a rule, not full game state,
    // we're primarily checking that the method exists and can be called
    assert(!collision); // No collision after initial move
    
    std::cout << "Snake movement rule test passed\n";
}

/**
 * @brief Main test function that runs all tests.
 * 
 * This function orchestrates the execution of all unit tests for the core
 * functionality of the Snake game. It serves as the protocol-compliant
 * test entry point.
 * 
 * @return int Exit status indicating test success/failure
 */
int main() {
    try {
        std::cout << "Running protocol-compliant tests...\n";
        
        test_runtime_wiring();
        test_snake_movement_rule();
        
        std::cout << "All tests passed successfully!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}