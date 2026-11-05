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
 * This test verifies that the game can be instantiated and run without errors,
 * and tests a simple rule implementation (e.g., checking if food is generated).
 */
TEST(GameTest, BasicRuntimeWiring) {
    // Test that we can create a game instance
    Game game;
    
    // Test that the game can be run without throwing exceptions
    // Note: This is a basic test - actual game loop testing would require more complex setup
    EXPECT_NO_THROW(game.run());
}

TEST(FoodTest, FoodGeneration) {
    // Test that food can be generated
    Food food;
    
    // Generate food at a random position
    food.generate();
    
    // Verify that food has a valid position (within map bounds)
    // This assumes a default map size of 20x20
    EXPECT_TRUE(food.getPosition().x >= 0 && food.getPosition().x < 20);
    EXPECT_TRUE(food.getPosition().y >= 0 && food.getPosition().y < 20);
}

TEST(RulesTest, CollisionDetection) {
    // Test collision detection logic
    Rules rules;
    
    // Create a simple scenario for testing
    Snake snake;
    Food food;
    
    // Move snake to a position where it might collide
    // For simplicity, assume snake starts at (0,0) and moves right
    snake.move(Direction::RIGHT);
    
    // Generate food at a position that would cause collision
    food.setPosition({0, 0});
    
    // Check if collision occurs when snake head is at same position as food
    bool collision = rules.checkCollision(snake, food);
    
    // Expect collision to occur when snake head is at same position as food
    EXPECT_TRUE(collision);
}

TEST(RulesTest, FoodConsumption) {
    // Test food consumption logic
    Rules rules;
    
    Snake snake;
    Food food;
    
    // Position food at snake's head position
    food.setPosition({0, 0});
    snake.setPosition({0, 0});
    
    // Simulate food consumption
    bool consumed = rules.checkFoodConsumption(snake, food);
    
    // Expect food to be consumed when snake head is at food position
    EXPECT_TRUE(consumed);
}

TEST(SnakeTest, SnakeMovement) {
    // Test snake movement logic
    Snake snake;
    
    // Get initial position
    auto initialPosition = snake.getPosition();
    
    // Move snake right
    snake.move(Direction::RIGHT);
    
    // Verify snake moved correctly
    auto newPosition = snake.getPosition();
    EXPECT_EQ(newPosition.x, initialPosition.x + 1);
    EXPECT_EQ(newPosition.y, initialPosition.y);
}

TEST(MapTest, MapBoundaries) {
    // Test map boundary handling
    Map map;
    
    // Test that map has reasonable dimensions
    EXPECT_GT(map.getWidth(), 0);
    EXPECT_GT(map.getHeight(), 0);
    
    // Test drawing doesn't throw errors
    EXPECT_NO_THROW(map.draw());
}