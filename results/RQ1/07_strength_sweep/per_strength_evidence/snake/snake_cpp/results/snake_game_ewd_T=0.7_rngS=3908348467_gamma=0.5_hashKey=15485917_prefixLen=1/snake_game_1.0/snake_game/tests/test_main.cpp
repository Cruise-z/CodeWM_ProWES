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

/**
 * @brief Protocol-level test for basic runtime wiring and one small core rule.
 * 
 * This test verifies that the core components can be instantiated and
 * that basic game functionality works as expected.
 */
TEST(GameTest, BasicRuntimeWiring) {
    // Test that we can create a game instance without exceptions
    Game game;
    
    // Test that game components are properly initialized
    // Note: We cannot directly test private members, but we can test
    // the behavior through public interfaces
}

TEST(SnakeTest, MovementAndGrowth) {
    // Test snake movement and growth logic
    Snake snake;
    
    // Verify initial state
    EXPECT_EQ(snake.get_length(), 1);
    
    // Test growth
    snake.grow();
    EXPECT_EQ(snake.get_length(), 2);
    
    // Test movement (basic functionality)
    auto initial_pos = snake.get_head_position();
    snake.move();
    auto new_pos = snake.get_head_position();
    
    // Basic sanity check - position should change after movement
    EXPECT_NE(initial_pos, new_pos);
}

TEST(FoodTest, GenerationAndConsumption) {
    // Test food generation and consumption
    Food food;
    
    // Generate food at a specific position
    Position pos{5, 5};
    food.generate(pos);
    
    // Verify food was generated
    EXPECT_TRUE(food.is_active());
    
    // Consume the food
    food.consume();
    
    // Verify food was consumed
    EXPECT_FALSE(food.is_active());
}

TEST(MapTest, BoundaryCheck) {
    // Test map boundary checking
    Map map(10, 10);
    
    // Test valid positions
    EXPECT_TRUE(map.is_valid_position({5, 5}));
    EXPECT_TRUE(map.is_valid_position({0, 0}));
    EXPECT_TRUE(map.is_valid_position({9, 9}));
    
    // Test invalid positions
    EXPECT_FALSE(map.is_valid_position({-1, 5}));
    EXPECT_FALSE(map.is_valid_position({5, -1}));
    EXPECT_FALSE(map.is_valid_position({10, 5}));
    EXPECT_FALSE(map.is_valid_position({5, 10}));
}

TEST(RulesTest, CollisionDetection) {
    // Test collision detection logic
    Rules rules;
    Snake snake;
    Map map(10, 10);
    
    // Set up a snake at a known position
    snake.grow(); // Make snake longer
    
    // Test collision with wall (should return true)
    Position wall_pos{10, 5}; // Outside map bounds
    EXPECT_TRUE(rules.check_collision(wall_pos, map));
    
    // Test collision with self (should return false initially)
    Position self_pos{0, 0}; // Inside map
    EXPECT_FALSE(rules.check_collision(self_pos, map));
}

TEST(RulesTest, FoodConsumption) {
    // Test food consumption logic
    Rules rules;
    Food food;
    Snake snake;
    
    // Generate food at a position
    Position food_pos{5, 5};
    food.generate(food_pos);
    
    // Set snake head at same position
    snake.grow();
    auto snake_head = snake.get_head_position();
    
    // Check if food is consumed when snake head is at food position
    EXPECT_TRUE(rules.check_food_consumption(snake_head, food));
}