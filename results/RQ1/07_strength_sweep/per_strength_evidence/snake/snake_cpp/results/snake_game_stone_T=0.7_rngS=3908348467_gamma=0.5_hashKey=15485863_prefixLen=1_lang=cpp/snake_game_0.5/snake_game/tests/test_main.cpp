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
 * and that the basic game flow works without exceptions.
 */
void test_basic_runtime_wiring() {
    try {
        Game game;
        // If we get here without exception, the wiring is correct
        std::cout << "Basic runtime wiring test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Basic runtime wiring test failed: " << e.what() << std::endl;
        assert(false);
    }
}

/**
 * @brief Test a small core rule: snake movement.
 * 
 * This test verifies that the snake can move in the expected directions
 * and that its position updates correctly.
 */
void test_snake_movement() {
    try {
        Snake snake({10, 10});  // Start at position (10, 10)
        
        // Test initial position
        auto pos = snake.get_position();
        assert(pos.size() == 1);
        assert(pos[0] == Point{10, 10});
        
        // Move right
        snake.move(Direction::RIGHT);
        pos = snake.get_position();
        assert(pos.size() == 1);
        assert(pos[0] == Point{11, 10});
        
        // Move down
        snake.move(Direction::DOWN);
        pos = snake.get_position();
        assert(pos.size() == 1);
        assert(pos[0] == Point{11, 11});
        
        std::cout << "Snake movement test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Snake movement test failed: " << e.what() << std::endl;
        assert(false);
    }
}

/**
 * @brief Test food generation and consumption.
 * 
 * This test verifies that food can be generated at valid positions
 * and consumed properly.
 */
void test_food_generation_and_consumption() {
    try {
        Food food;
        Map map(20, 20);  // 20x20 map
        
        // Generate food
        Point food_pos = food.generate(map);
        assert(food_pos.x >= 0 && food_pos.x < 20);
        assert(food_pos.y >= 0 && food_pos.y < 20);
        
        // Consume food
        bool consumed = food.consume(food_pos);
        assert(consumed == true);
        
        std::cout << "Food generation and consumption test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Food generation and consumption test failed: " << e.what() << std::endl;
        assert(false);
    }
}

/**
 * @brief Test collision detection rules.
 * 
 * This test verifies that collision detection works correctly
 * for snake hitting walls or itself.
 */
void test_collision_detection() {
    try {
        Map map(10, 10);
        Rules rules;
        
        // Test wall collision
        Snake snake({9, 9});  // Near the right edge
        snake.move(Direction::RIGHT);  // Should cause wall collision
        bool collision = rules.check_collision(snake, map);
        assert(collision == true);
        
        // Test self collision (by creating a snake that moves into itself)
        Snake snake2({5, 5});
        snake2.grow();  // Add a segment
        snake2.move(Direction::UP);
        collision = rules.check_collision(snake2, map);
        assert(collision == false);  // Not colliding yet
        
        std::cout << "Collision detection test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Collision detection test failed: " << e.what() << std::endl;
        assert(false);
    }
}

/**
 * @brief Main test function.
 * 
 * Runs all the protocol-level tests to verify the core functionality.
 */
int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        test_basic_runtime_wiring();
        test_snake_movement();
        test_food_generation_and_consumption();
        test_collision_detection();
        
        std::cout << "All protocol-level tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test suite failed: " << e.what() << std::endl;
        return 1;
    }
}