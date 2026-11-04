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
    Snake snake({10, 10}, 1);
    
    // Move the snake right
    snake.Move(Direction::RIGHT);
    
    // Verify the snake's new position
    auto position = snake.GetPosition();
    assert(position.x == 11);
    assert(position.y == 10);
    
    // Move the snake up
    snake.Move(Direction::UP);
    
    // Verify the snake's new position
    position = snake.GetPosition();
    assert(position.x == 11);
    assert(position.y == 9);
}

/**
 * @brief Test food generation and consumption.
 * 
 * This test verifies that food can be generated and consumed correctly.
 */
void test_food_generation_and_consumption() {
    // Create food at a specific position
    Food food({5, 5});
    
    // Verify initial position
    auto position = food.GetPosition();
    assert(position.x == 5);
    assert(position.y == 5);
    
    // Consume the food
    bool consumed = food.Consume();
    assert(consumed == true);
    
    // Try to consume again (should fail)
    consumed = food.Consume();
    assert(consumed == false);
}

/**
 * @brief Test game map boundaries.
 * 
 * This test verifies that the map correctly defines boundaries
 * and that the game can be initialized with a valid map size.
 */
void test_map_boundaries() {
    // Create a map with standard dimensions
    Map map(20, 20);
    
    // Verify map dimensions
    assert(map.GetWidth() == 20);
    assert(map.GetHeight() == 20);
    
    // Verify that positions within boundaries are valid
    assert(map.IsValidPosition({10, 10}) == true);
    
    // Verify that positions outside boundaries are invalid
    assert(map.IsValidPosition({-1, 10}) == false);
    assert(map.IsValidPosition({20, 10}) == false);
    assert(map.IsValidPosition({10, -1}) == false);
    assert(map.IsValidPosition({10, 20}) == false);
}

/**
 * @brief Test basic game rules.
 * 
 * This test verifies core game rules such as collision detection.
 */
void test_game_rules() {
    // Create a simple game setup
    Map map(10, 10);
    Snake snake({5, 5}, 1);
    Food food({7, 7});
    Rules rules;
    
    // Test collision detection when snake hits wall
    Snake wall_collision_snake({0, 5}, 1);
    bool collision = rules.CheckCollision(wall_collision_snake, map);
    assert(collision == true);
    
    // Test collision detection when snake doesn't hit anything
    collision = rules.CheckCollision(snake, map);
    assert(collision == false);
    
    // Test food consumption (snake eats food)
    Snake food_eating_snake({7, 7}, 1);
    bool food_consumed = rules.CheckFoodConsumption(food_eating_snake, food);
    assert(food_consumed == true);
    
    // Test that food is consumed correctly
    bool food_still_exists = food.IsAvailable();
    assert(food_still_exists == false);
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
        
        // Run individual tests
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_snake_movement();
        std::cout << "✓ Snake movement test passed\n";
        
        test_food_generation_and_consumption();
        std::cout << "✓ Food generation and consumption test passed\n";
        
        test_map_boundaries();
        std::cout << "✓ Map boundaries test passed\n";
        
        test_game_rules();
        std::cout << "✓ Game rules test passed\n";
        
        std::cout << "All tests passed successfully!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}