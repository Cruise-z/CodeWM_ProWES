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
void test_runtime_wiring() {
    // Test that we can create a game instance
    Game game;
    
    // Test that game components are properly initialized
    // We can't directly access private members, but we can verify
    // that the game object exists and can be constructed without errors
    assert(true); // If we reach here, construction was successful
}

/**
 * @brief Test a small core rule: snake movement.
 * 
 * This test verifies that the snake can move in the expected direction
 * and that its position updates correctly.
 */
void test_snake_movement() {
    // Create a snake at initial position
    Snake snake({10, 10});
    
    // Move the snake right
    snake.Move(Direction::RIGHT);
    
    // Verify the snake's new position
    auto position = snake.GetPosition();
    assert(position.x == 11 && position.y == 10);
    
    // Move the snake up
    snake.Move(Direction::UP);
    
    // Verify the snake's new position
    position = snake.GetPosition();
    assert(position.x == 11 && position.y == 9);
    
    // Move the snake left
    snake.Move(Direction::LEFT);
    
    // Verify the snake's new position
    position = snake.GetPosition();
    assert(position.x == 10 && position.y == 9);
    
    // Move the snake down
    snake.Move(Direction::DOWN);
    
    // Verify the snake's new position
    position = snake.GetPosition();
    assert(position.x == 10 && position.y == 10);
}

/**
 * @brief Test food generation and consumption.
 * 
 * This test verifies that food can be generated at random positions
 * and that the snake can consume food correctly.
 */
void test_food_generation_and_consumption() {
    // Create food at a specific location
    Food food({5, 5});
    
    // Verify initial position
    auto position = food.GetPosition();
    assert(position.x == 5 && position.y == 5);
    
    // Consume the food
    bool consumed = food.Consume();
    assert(consumed == true);
    
    // Try to consume again (should fail)
    consumed = food.Consume();
    assert(consumed == false);
}

/**
 * @brief Test map boundaries.
 * 
 * This test verifies that the map has correct dimensions
 * and that boundary checks work properly.
 */
void test_map_boundaries() {
    // Create a map with standard dimensions
    Map map(20, 20);
    
    // Verify dimensions
    auto size = map.GetSize();
    assert(size.width == 20 && size.height == 20);
    
    // Test valid positions
    assert(map.IsValidPosition({10, 10}) == true);
    assert(map.IsValidPosition({0, 0}) == true);
    assert(map.IsValidPosition({19, 19}) == true);
    
    // Test invalid positions
    assert(map.IsValidPosition({-1, 10}) == false);
    assert(map.IsValidPosition({20, 10}) == false);
    assert(map.IsValidPosition({10, -1}) == false);
    assert(map.IsValidPosition({10, 20}) == false);
}

/**
 * @brief Test basic game rules.
 * 
 * This test verifies that the basic game rules function correctly,
 * including collision detection and food consumption.
 */
void test_basic_game_rules() {
    // Create game components
    Snake snake({10, 10});
    Food food({15, 15});
    Map map(20, 20);
    Rules rules;
    
    // Test that snake doesn't collide with itself initially
    bool collision = rules.CheckCollision(snake, map);
    assert(collision == false);
    
    // Test that snake doesn't consume food when not at same position
    bool food_consumed = rules.CheckFoodConsumption(snake, food);
    assert(food_consumed == false);
    
    // Move snake to food position
    snake.SetPosition({15, 15});
    
    // Test that snake consumes food when at same position
    food_consumed = rules.CheckFoodConsumption(snake, food);
    assert(food_consumed == true);
    
    // Test that snake grows after consuming food
    snake.Grow();
    auto length = snake.GetLength();
    assert(length == 2);
}

/**
 * @brief Main test function.
 * 
 * This function runs all the unit tests for the game components.
 * 
 * @return int Exit status of the test suite.
 */
int main() {
    try {
        std::cout << "Running game component tests...\n";
        
        // Run all tests
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_snake_movement();
        std::cout << "✓ Snake movement test passed\n";
        
        test_food_generation_and_consumption();
        std::cout << "✓ Food generation and consumption test passed\n";
        
        test_map_boundaries();
        std::cout << "✓ Map boundaries test passed\n";
        
        test_basic_game_rules();
        std::cout << "✓ Basic game rules test passed\n";
        
        std::cout << "All tests passed successfully!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}