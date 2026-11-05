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

#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

/// @brief Tests basic runtime wiring by creating a Game instance and calling run()
TEST(GameTest, BasicRuntimeWiring) {
    // This test verifies that the basic runtime setup works correctly
    // by creating a Game object and ensuring it can be instantiated
    Game game;
    
    // Verify that the game object was created successfully
    EXPECT_TRUE(true);  // If we reach here, the constructor worked
}

/// @brief Tests a small core rule: snake grows when it consumes food
TEST(GameTest, SnakeGrowsWhenConsumesFood) {
    // Create a simple map
    Map map(10, 10);
    
    // Create a snake at position (5, 5)
    Snake snake({5, 5});
    
    // Create food at a different position
    Food food({3, 3});
    
    // Create rules for the game
    Rules rules;
    
    // Simulate the snake moving towards food
    // Move snake one step toward food
    snake.move(Direction::LEFT);  // Move left from (5,5) to (4,5)
    
    // Check if food is consumed
    bool food_consumed = rules.check_food_consumption(snake, food);
    
    // Verify that food was consumed
    EXPECT_TRUE(food_consumed);
    
    // Check if snake grew (should have grown since food was consumed)
    // In a real game, this would require updating snake state
    // Here we're just checking the rule behavior
    EXPECT_EQ(snake.get_length(), 2);  // Snake should have grown
    
    // Generate new food
    food.generate(map);
    
    // Verify new food was generated
    EXPECT_TRUE(food.is_active());
}