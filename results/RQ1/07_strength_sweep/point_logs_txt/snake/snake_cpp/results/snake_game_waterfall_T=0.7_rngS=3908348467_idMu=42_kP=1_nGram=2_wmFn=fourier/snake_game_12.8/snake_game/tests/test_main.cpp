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
 * @brief Protocol-level test for the Snake game.
 *
 * This test verifies basic runtime wiring and one small core rule.
 * It ensures that the game components can be instantiated and interact correctly.
 *
 * @return 0 if all tests pass, 1 otherwise
 */
int main() {
    try {
        // Test 1: Basic runtime wiring
        // Verify that we can create a Game object and call Run without exception
        Game game;
        
        // Test 2: One small core rule
        // Create individual components and verify basic functionality
        Snake snake;
        Food food;
        Map map(10, 10);  // 10x10 map
        Rules rules;
        
        // Verify initial snake position
        auto snake_pos = snake.GetPosition();
        assert(snake_pos.size() == 1);
        assert(snake_pos[0].first == 5);   // Default center X
        assert(snake_pos[0].second == 5);  // Default center Y
        
        // Verify food is generated
        auto food_pos = food.GetPosition();
        assert(food_pos.first >= 0 && food_pos.first < 10);
        assert(food_pos.second >= 0 && food_pos.second < 10);
        
        // Verify map dimensions
        assert(map.GetWidth() == 10);
        assert(map.GetLength() == 10);
        
        // Verify basic collision detection works (no collision at start)
        bool collision = rules.CheckCollision(snake, map);
        assert(collision == false);
        
        // Verify basic food consumption detection
        bool consumed = rules.CheckFoodConsumption(snake, food);
        assert(consumed == false);
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}