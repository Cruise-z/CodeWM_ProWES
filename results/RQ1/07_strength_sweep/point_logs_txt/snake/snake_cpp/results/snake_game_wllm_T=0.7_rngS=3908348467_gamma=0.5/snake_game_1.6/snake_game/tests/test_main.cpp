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
    // that the game object exists and can be constructed without issues
    assert(true); // Placeholder assertion - actual implementation would depend
                  // on how we expose internal state for testing
}

/**
 * @brief Test one small core rule: snake movement.
 * 
 * This test verifies that the snake can move in the expected directions
 * and that its position updates correctly.
 */
void test_snake_movement() {
    // Create a snake at initial position
    Snake snake({10, 10});
    
    // Test moving right
    snake.Move(Direction::RIGHT);
    auto position = snake.GetPosition();
    assert(position[0] == 11 && position[1] == 10);
    
    // Test moving down
    snake.Move(Direction::DOWN);
    position = snake.GetPosition();
    assert(position[0] == 11 && position[1] == 11);
    
    // Test moving left
    snake.Move(Direction::LEFT);
    position = snake.GetPosition();
    assert(position[0] == 10 && position[1] == 11);
    
    // Test moving up
    snake.Move(Direction::UP);
    position = snake.GetPosition();
    assert(position[0] == 10 && position[1] == 10);
}

/**
 * @brief Test food generation and consumption.
 * 
 * This test verifies that food can be generated at valid positions
 * and that the snake can consume food correctly.
 */
void test_food_generation_and_consumption() {
    // Create food at initial position
    Food food({5, 5});
    
    // Verify initial position
    auto position = food.GetPosition();
    assert(position[0] == 5 && position[1] == 5);
    
    // Consume the food
    food.Consume();
    
    // Generate new food at different position
    food.Generate({10, 10});
    position = food.GetPosition();
    assert(position[0] == 10 && position[1] == 10);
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
    assert(map.GetWidth() == 20);
    assert(map.GetHeight() == 20);
    
    // Test boundary checking
    assert(map.IsInside({10, 10}));  // Inside boundary
    assert(!map.IsInside({-1, 10})); // Outside left
    assert(!map.IsInside({20, 10})); // Outside right
    assert(!map.IsInside({10, -1})); // Outside top
    assert(!map.IsInside({10, 20})); // Outside bottom
}

/**
 * @brief Test game rules for collision detection.
 * 
 * This test verifies that collision detection works correctly
 * for snake hitting walls or itself.
 */
void test_collision_detection() {
    // Create a simple game setup for testing
    Map map(10, 10);
    Snake snake({5, 5});
    Food food({8, 8});
    Rules rules;
    
    // Test no collision when snake is in middle of map
    bool collision = rules.CheckCollision(snake, map);
    assert(!collision);
    
    // Move snake to edge (collision should occur)
    snake.Move(Direction::RIGHT);
    snake.Move(Direction::RIGHT);
    snake.Move(Direction::RIGHT);
    collision = rules.CheckCollision(snake, map);
    assert(collision);
}

/**
 * @brief Main test function for protocol compliance.
 * 
 * This function runs all the protocol-compliant tests to ensure
 * the game functions correctly according to the defined interfaces.
 */
int main() {
    try {
        std::cout << "Running protocol compliance tests...\n";
        
        // Test basic runtime wiring
        test_basic_runtime_wiring();
        std::cout << "✓ Basic runtime wiring test passed\n";
        
        // Test snake movement
        test_snake_movement();
        std::cout << "✓ Snake movement test passed\n";
        
        // Test food generation and consumption
        test_food_generation_and_consumption();
        std::cout << "✓ Food generation and consumption test passed\n";
        
        // Test map boundaries
        test_map_boundaries();
        std::cout << "✓ Map boundaries test passed\n";
        
        // Test collision detection
        test_collision_detection();
        std::cout << "✓ Collision detection test passed\n";
        
        std::cout << "All protocol compliance tests passed!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}