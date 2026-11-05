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
 * @brief Tests basic runtime wiring of the game components.
 * 
 * This test ensures that the core game components can be instantiated
 * and that the basic game flow works without throwing exceptions.
 */
TEST(GameTest, BasicRuntimeWiring) {
    // Test that we can create a game instance
    Game game;
    
    // Test that the game can be run without throwing exceptions
    // Note: This is a basic test - more comprehensive testing
    // would require mocking or more sophisticated testing
    EXPECT_NO_THROW(game.run());
}

/**
 * @brief Tests a small core rule: snake movement and growth.
 * 
 * This test verifies that the snake can move and grow when it consumes food,
 * which is a fundamental aspect of the game rules.
 */
TEST(RulesTest, SnakeMovementAndGrowth) {
    // Create game components
    Snake snake;
    Food food;
    Map map(10, 10);  // 10x10 map
    Rules rules;
    
    // Initialize snake at starting position
    snake.set_position({5, 5});
    snake.set_direction(Direction::UP);
    
    // Generate food at a known position
    food.generate(map.get_width(), map.get_height());
    
    // Simulate snake moving and consuming food
    snake.move();
    
    // Verify snake moved
    auto current_pos = snake.get_position();
    EXPECT_EQ(current_pos.x, 5);
    EXPECT_EQ(current_pos.y, 4);  // Moved up
    
    // Grow the snake (simulate food consumption)
    snake.grow();
    
    // Verify snake grew
    EXPECT_EQ(snake.get_length(), 2);  // Should have grown
    
    // Test collision detection with walls
    snake.set_position({0, 0});  // Position at wall
    snake.set_direction(Direction::LEFT);  // Move into wall
    
    // This should trigger a collision with wall
    bool collision = rules.check_collision(snake, map);
    EXPECT_TRUE(collision);
}

/**
 * @brief Tests food generation and consumption.
 * 
 * Ensures that food can be generated at valid positions and consumed properly.
 */
TEST(FoodTest, FoodGenerationAndConsumption) {
    Map map(10, 10);
    Food food;
    
    // Generate food
    food.generate(map.get_width(), map.get_height());
    
    // Verify food was generated
    auto food_pos = food.get_position();
    EXPECT_TRUE(food_pos.x >= 0 && food_pos.x < map.get_width());
    EXPECT_TRUE(food_pos.y >= 0 && food_pos.y < map.get_height());
    
    // Consume food
    food.consume();
    
    // Verify food was consumed (reset position)
    auto new_pos = food.get_position();
    EXPECT_NE(new_pos.x, food_pos.x);  // Position should change after consumption
    EXPECT_NE(new_pos.y, food_pos.y);  // Position should change after consumption
}