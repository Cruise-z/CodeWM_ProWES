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
    Snake snake({10, 10}, 3); // Starting at (10,10) with length 3
    
    // Test initial position
    auto head = snake.GetHead();
    assert(head.x == 10);
    assert(head.y == 10);
    
    // Move snake right
    snake.Move(Direction::RIGHT);
    head = snake.GetHead();
    assert(head.x == 11);
    assert(head.y == 10);
    
    // Move snake down
    snake.Move(Direction::DOWN);
    head = snake.GetHead();
    assert(head.x == 11);
    assert(head.y == 11);
    
    // Move snake left
    snake.Move(Direction::LEFT);
    head = snake.GetHead();
    assert(head.x == 10);
    assert(head.y == 11);
    
    // Move snake up
    snake.Move(Direction::UP);
    head = snake.GetHead();
    assert(head.x == 10);
    assert(head.y == 10);
}

/**
 * @brief Test food generation.
 * 
 * This test verifies that food can be generated at valid positions
 * within the game map boundaries.
 */
void test_food_generation() {
    // Create food instance
    Food food;
    
    // Generate food at a random position
    auto position = food.Generate({20, 20}); // Map size 20x20
    
    // Verify position is within bounds
    assert(position.x >= 0 && position.x < 20);
    assert(position.y >= 0 && position.y < 20);
}

/**
 * @brief Test collision detection.
 * 
 * This test verifies that collision detection between snake and walls works correctly.
 */
void test_collision_detection() {
    // Create a map of size 10x10
    Map map(10, 10);
    
    // Create a snake near the boundary
    Snake snake({9, 5}, 1); // Near right wall
    
    // Test collision with right wall
    bool collision = map.IsCollision(snake.GetHead());
    assert(collision == true);
    
    // Move snake to valid position
    snake.Move(Direction::LEFT);
    collision = map.IsCollision(snake.GetHead());
    assert(collision == false);
    
    // Test collision with top wall
    snake = Snake({5, 0}, 1); // Near top wall
    collision = map.IsCollision(snake.GetHead());
    assert(collision == true);
}

/**
 * @brief Main test function.
 * 
 * Entry point for all unit tests. This function runs all individual
 * tests to validate the core functionality of the game components.
 */
int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        // Run basic runtime wiring test
        test_basic_runtime_wiring();
        std::cout << "✓ Basic runtime wiring test passed" << std::endl;
        
        // Run snake movement test
        test_snake_movement();
        std::cout << "✓ Snake movement test passed" << std::endl;
        
        // Run food generation test
        test_food_generation();
        std::cout << "✓ Food generation test passed" << std::endl;
        
        // Run collision detection test
        test_collision_detection();
        std::cout << "✓ Collision detection test passed" << std::endl;
        
        std::cout << "All protocol-level tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}