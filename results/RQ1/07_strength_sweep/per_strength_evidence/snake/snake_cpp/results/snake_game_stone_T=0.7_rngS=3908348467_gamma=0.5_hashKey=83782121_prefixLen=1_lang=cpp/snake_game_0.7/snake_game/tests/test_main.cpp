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
void TestRuntimeWiring() {
    // Test that we can create a Game object
    Game game;
    
    // Test that we can create other core components
    Snake snake;
    Food food;
    Map map;
    Rules rules;
    
    // Test basic functionality of Snake
    snake.Move();  // Should not throw
    
    // Test basic functionality of Food
    food.Generate();  // Should not throw
    
    // Test basic functionality of Map
    map.Draw();  // Should not throw
    
    // Test basic functionality of Rules
    rules.CheckCollision();  // Should not throw
    rules.CheckFoodConsumption();  // Should not throw
    rules.UpdateGameState();  // Should not throw
    
    std::cout << "Runtime wiring test passed." << std::endl;
}

/**
 * @brief Test one small core rule: snake movement.
 * 
 * This test verifies that the snake's movement logic works correctly
 * by checking its position before and after a move operation.
 */
void TestSnakeMovement() {
    Snake snake;
    
    // Get initial position
    auto initial_position = snake.GetPosition();
    
    // Move the snake
    snake.Move();
    
    // Check that position has changed (simple check)
    auto new_position = snake.GetPosition();
    
    // Basic assertion - positions should be different after moving
    assert(initial_position != new_position);
    
    std::cout << "Snake movement test passed." << std::endl;
}

/**
 * @brief Main test function.
 * 
 * This function runs all the tests to verify the basic runtime wiring
 * and core game rules.
 * 
 * @return int Exit status of the test suite.
 */
int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        // Test basic runtime wiring
        TestRuntimeWiring();
        
        // Test core rule: snake movement
        TestSnakeMovement();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}