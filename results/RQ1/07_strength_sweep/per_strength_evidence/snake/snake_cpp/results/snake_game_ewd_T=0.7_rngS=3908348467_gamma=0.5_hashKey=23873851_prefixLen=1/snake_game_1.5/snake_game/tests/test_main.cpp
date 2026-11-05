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
void test_runtime_wiring() {
    // Test that we can create a game object
    Game game;
    
    // Test that we can create a snake object
    Snake snake;
    
    // Test that we can create a food object
    Food food;
    
    // Test that we can create a map object
    Map map;
    
    // Test that we can create a rules object
    Rules rules;
    
    // Verify that basic methods don't throw
    try {
        snake.move();
        food.generate();
        map.draw();
        rules.check_collision();
        rules.check_food_consumption();
        rules.update_game_state();
    } catch (...) {
        assert(false && "Basic method calls should not throw");
    }
}

/**
 * @brief Test one small core rule: snake growth after eating food.
 * 
 * This test checks that when the snake consumes food, it grows correctly.
 */
void test_snake_growth_rule() {
    // Create a snake at a known position
    Snake snake;
    
    // Create food at a known position
    Food food;
    food.generate();
    
    // Simulate the snake moving towards the food
    // In a real scenario, this would involve input handling
    // For now, we'll directly test the growth logic
    
    // Check initial state
    assert(snake.get_length() == 1 && "Initial snake length should be 1");
    
    // Simulate food consumption
    // Note: In a full implementation, this would involve checking collision
    // and calling snake.grow()
    // For this simple test, we'll directly call grow to verify behavior
    
    snake.grow();
    
    // Check that snake grew
    assert(snake.get_length() == 2 && "Snake should have grown to length 2");
}

/**
 * @brief Main test function that runs all tests.
 * 
 * This function orchestrates running all the unit tests for the core game logic.
 * It follows the protocol requirements by focusing on pure logic modules
 * and avoiding environment-dependent testing.
 * 
 * @return int Exit status indicating success or failure
 */
int main() {
    try {
        std::cout << "Running protocol-compliant tests...\n";
        
        // Run the runtime wiring test
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        // Run the core rule test
        test_snake_growth_rule();
        std::cout << "✓ Snake growth rule test passed\n";
        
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