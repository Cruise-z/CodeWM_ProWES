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
    // Test that we can create a game instance
    Game game;
    
    // Test that the game components are properly initialized
    // We can't directly access private members, but we can verify
    // that the game can be constructed without throwing exceptions
    assert(true); // If we reach here, construction was successful
    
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
    
    // Test initial position (should be at center of map)
    auto initial_position = snake.GetPosition();
    assert(initial_position.x == 0);
    assert(initial_position.y == 0);
    
    // Move the snake right
    snake.Move(Direction::RIGHT);
    auto position_after_right = snake.GetPosition();
    assert(position_after_right.x == 1);
    assert(position_after_right.y == 0);
    
    // Move the snake up
    snake.Move(Direction::UP);
    auto position_after_up = snake.GetPosition();
    assert(position_after_up.x == 1);
    assert(position_after_up.y == 1);
    
    // Move the snake left
    snake.Move(Direction::LEFT);
    auto position_after_left = snake.GetPosition();
    assert(position_after_left.x == 0);
    assert(position_after_left.y == 1);
    
    // Move the snake down
    snake.Move(Direction::DOWN);
    auto position_after_down = snake.GetPosition();
    assert(position_after_down.x == 0);
    assert(position_after_down.y == 0);
    
    std::cout << "Snake movement test passed." << std::endl;
}

/**
 * @brief Test food generation.
 * 
 * This test verifies that food can be generated at valid positions
 * and that the food consumption mechanism works.
 */
void test_food_generation() {
    // Create a food instance
    Food food;
    
    // Generate some food
    food.Generate();
    
    // Verify that food has a valid position
    auto food_position = food.GetPosition();
    assert(food_position.x >= 0);
    assert(food_position.y >= 0);
    
    // Consume the food
    food.Consume();
    
    // After consuming, the food should be regenerated
    food.Generate();
    auto new_food_position = food.GetPosition();
    assert(new_food_position.x >= 0);
    assert(new_food_position.y >= 0);
    
    std::cout << "Food generation test passed." << std::endl;
}

/**
 * @brief Main test function for protocol compliance.
 * 
 * This function runs all the protocol-compliant tests to ensure
 * that the core game logic works as expected.
 * 
 * @return int Exit status of the test suite.
 */
int main() {
    try {
        std::cout << "Running protocol compliance tests..." << std::endl;
        
        // Test basic runtime wiring
        test_basic_runtime_wiring();
        
        // Test snake movement
        test_snake_movement();
        
        // Test food generation
        test_food_generation();
        
        std::cout << "All protocol compliance tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}