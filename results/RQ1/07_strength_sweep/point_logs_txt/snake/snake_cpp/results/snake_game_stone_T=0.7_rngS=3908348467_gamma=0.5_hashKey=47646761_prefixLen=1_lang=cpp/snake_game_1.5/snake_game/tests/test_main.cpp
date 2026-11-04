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
 * @brief Test one small core rule: snake movement.
 * 
 * This test checks that the snake can move in the basic directions
 * and that its position updates correctly.
 */
void test_snake_movement() {
    try {
        Snake snake({10, 10});  // Start at position (10, 10)
        
        // Test moving right
        snake.move(Direction::RIGHT);
        auto pos = snake.getPosition();
        assert(pos.x == 11 && pos.y == 10);
        
        // Test moving down
        snake.move(Direction::DOWN);
        pos = snake.getPosition();
        assert(pos.x == 11 && pos.y == 11);
        
        // Test moving left
        snake.move(Direction::LEFT);
        pos = snake.getPosition();
        assert(pos.x == 10 && pos.y == 11);
        
        // Test moving up
        snake.move(Direction::UP);
        pos = snake.getPosition();
        assert(pos.x == 10 && pos.y == 10);
        
        std::cout << "Snake movement test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Snake movement test failed: " << e.what() << std::endl;
        assert(false);
    }
}

/**
 * @brief Test food generation.
 * 
 * This test verifies that food can be generated at random positions
 * within the game map boundaries.
 */
void test_food_generation() {
    try {
        Map map(20, 20);  // Create a 20x20 map
        Food food(map);
        
        // Generate food
        food.generate();
        auto position = food.getPosition();
        
        // Verify that the food position is within map bounds
        assert(position.x >= 0 && position.x < 20);
        assert(position.y >= 0 && position.y < 20);
        
        std::cout << "Food generation test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Food generation test failed: " << e.what() << std::endl;
        assert(false);
    }
}

/**
 * @brief Main test function for protocol compliance.
 * 
 * This function runs all the protocol-compliant tests to ensure
 * the basic functionality works as expected.
 */
int main() {
    try {
        test_runtime_wiring();
        test_snake_movement();
        test_food_generation();
        std::cout << "All protocol tests passed!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}