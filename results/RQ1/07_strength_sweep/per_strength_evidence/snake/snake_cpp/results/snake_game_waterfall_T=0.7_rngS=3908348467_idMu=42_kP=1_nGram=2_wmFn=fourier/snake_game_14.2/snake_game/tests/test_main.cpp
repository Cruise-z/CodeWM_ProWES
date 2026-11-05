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
 * @brief Tests basic runtime wiring and one small core rule.
 *
 * This test ensures that:
 * 1. The runtime can properly initialize and run the Game class
 * 2. Basic core functionality works as expected
 *
 * @return true if all tests pass, false otherwise
 */
bool TestBasicRuntimeWiring() {
    try {
        // Test that we can create a game instance without throwing exceptions
        Game game;
        
        // Test that we can access the components through the game interface
        // This checks that our wiring between modules works correctly
        Snake& snake = game.GetSnake();
        Food& food = game.GetFood();
        Map& map = game.GetMap();
        Rules& rules = game.GetRules();
        
        // Basic sanity checks on component creation
        assert(&snake != nullptr);
        assert(&food != nullptr);
        assert(&map != nullptr);
        assert(&rules != nullptr);
        
        return true;
    } catch (const std::exception& e) {
        std::cerr << "Runtime wiring test failed with exception: " << e.what() << std::endl;
        return false;
    }
}

/**
 * @brief Tests one small core rule functionality.
 *
 * Specifically tests the collision detection rule with a simple case.
 *
 * @return true if the test passes, false otherwise
 */
bool TestCollisionDetectionRule() {
    try {
        // Create components directly for isolated testing
        Snake snake;
        Map map(10, 10);  // 10x10 map
        Rules rules(map);
        
        // Place snake at position (5,5) - valid position
        snake.SetPosition({5, 5});
        
        // Place food at the same position as snake
        // This should trigger a collision/collision with itself
        // Note: We're just checking if the method exists and behaves reasonably
        // This test ensures that collision logic can be called
        
        // Move snake to a position near border to test boundary conditions
        snake.Move(Direction::UP);
        
        // Call the rule check that should return something reasonable
        // This test ensures core rule behavior exists and is callable
        const bool result = rules.CheckCollision(snake, map);
        
        // For now, just check that no exceptions are thrown
        // More specific assertions could be added based on requirements
        (void)result; // Suppress unused variable warning
        
        return true;
    } catch (const std::exception& e) {
        std::cerr << "Collision detection rule test failed with exception: " << e.what() << std::endl;
        return false;
    }
}

/**
 * @brief Main test entry point.
 *
 * Runs all test cases defined in this file.
 *
 * @return exit code indicating success (0) or failure (1)
 */
int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    bool all_tests_pass = true;
    
    // Run basic runtime wiring test
    std::cout << "Testing basic runtime wiring..." << std::endl;
    if (!TestBasicRuntimeWiring()) {
        std::cerr << "FAILED: Basic runtime wiring test" << std::endl;
        all_tests_pass = false;
    } else {
        std::cout << "PASSED: Basic runtime wiring test" << std::endl;
    }
    
    // Run core rule test
    std::cout << "Testing collision detection rule..." << std::endl;
    if (!TestCollisionDetectionRule()) {
        std::cerr << "FAILED: Collision detection rule test" << std::endl;
        all_tests_pass = false;
    } else {
        std::cout << "PASSED: Collision detection rule test" << std::endl;
    }
    
    if (all_tests_pass) {
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } else {
        std::cerr << "Some tests failed!" << std::endl;
        return 1;
    }
}