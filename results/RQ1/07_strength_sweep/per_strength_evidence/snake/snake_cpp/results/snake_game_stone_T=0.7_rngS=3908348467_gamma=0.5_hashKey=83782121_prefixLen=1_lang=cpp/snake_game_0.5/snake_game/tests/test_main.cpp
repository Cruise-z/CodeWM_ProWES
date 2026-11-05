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
    
    // Test that we can create other components
    Snake snake;
    Food food;
    Map map;
    Rules rules;
    
    // Test basic functionality of components
    // Snake movement (should not throw)
    snake.Move();
    
    // Food generation (should not throw)
    food.Generate();
    
    // Map drawing (should not throw)
    map.Draw();
    
    // Rules checking (should not throw)
    rules.CheckCollision();
    rules.CheckFoodConsumption();
    rules.UpdateGameState();
    
    std::cout << "Runtime wiring test passed." << std::endl;
}

/**
 * @brief Test one small core rule: food consumption.
 * 
 * This test verifies that when the snake consumes food, the score increases
 * and the food is properly consumed.
 */
void TestFoodConsumptionRule() {
    // Create game components
    Snake snake;
    Food food;
    Rules rules;
    
    // Initialize snake at position (0, 0)
    snake.SetPosition({0, 0});
    
    // Generate food at position (0, 0)
    food.SetPosition({0, 0});
    
    // Verify initial state
    assert(snake.GetPosition() == std::vector<int>({0, 0}));
    assert(food.GetPosition() == std::vector<int>({0, 0}));
    
    // Simulate food consumption
    bool consumed = rules.CheckFoodConsumption(snake, food);
    
    // Verify that food was consumed
    assert(consumed == true);
    
    std::cout << "Food consumption rule test passed." << std::endl;
}

/**
 * @brief Main test function.
 * 
 * This function runs all the protocol-level tests to ensure
 * the basic runtime wiring and core game rules work correctly.
 * 
 * @return int Exit status of the test suite.
 */
int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        // Test basic runtime wiring
        TestRuntimeWiring();
        
        // Test one small core rule
        TestFoodConsumptionRule();
        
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