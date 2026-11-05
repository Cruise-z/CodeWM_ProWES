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
    // Note: This is a basic test; actual game loop testing would require more complex mocking
    EXPECT_NO_THROW(game.run());
}

TEST(FoodTest, FoodGeneration) {
    // Test that food can be generated
    Food food;
    
    // Generate food at a random position
    food.generate();
    
    // Verify that food has a valid position (within map bounds)
    // This assumes a default map size of 20x20
    EXPECT_TRUE(food.getPosition().first >= 0 && food.getPosition().first < 20);
    EXPECT_TRUE(food.getPosition().second >= 0 && food.getPosition().second < 20);
}

TEST(RulesTest, CollisionDetection) {
    // Test collision detection logic
    Rules rules;
    
    // Create a snake at position (5, 5)
    Snake snake;
    snake.setPosition({5, 5});
    
    // Create food at position (5, 5) - same position as snake head
    Food food;
    food.setPosition({5, 5});
    
    // Check if collision occurs
    bool collision = rules.checkCollision(snake, food);
    
    // Expect collision since snake head and food are at the same position
    EXPECT_TRUE(collision);
}

TEST(RulesTest, FoodConsumption) {
    // Test food consumption logic
    Rules rules;
    
    // Create a snake at position (5, 5)
    Snake snake;
    snake.setPosition({5, 5});
    
    // Create food at position (5, 5) - same position as snake head
    Food food;
    food.setPosition({5, 5});
    
    // Check if food is consumed
    bool consumed = rules.checkFoodConsumption(snake, food);
    
    // Expect food to be consumed since snake head and food are at the same position
    EXPECT_TRUE(consumed);
}

TEST(MapTest, MapBoundaries) {
    // Test map boundary checking
    Map map;
    
    // Test position within bounds
    EXPECT_TRUE(map.isWithinBounds({10, 10}));
    
    // Test position outside bounds (negative)
    EXPECT_FALSE(map.isWithinBounds({-1, 5}));
    
    // Test position outside bounds (exceeding max)
    EXPECT_FALSE(map.isWithinBounds({25, 5}));
}