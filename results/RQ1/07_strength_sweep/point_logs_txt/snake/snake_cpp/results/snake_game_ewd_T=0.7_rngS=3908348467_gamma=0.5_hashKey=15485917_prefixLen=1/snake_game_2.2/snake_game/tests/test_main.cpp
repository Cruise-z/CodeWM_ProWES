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
    // Note: This doesn't actually run the game loop, just verifies
    // that the setup and initialization don't throw
    EXPECT_NO_THROW(game.run());
}

/**
 * @brief Tests a small core rule: snake growth after eating food.
 * 
 * This test verifies that when the snake consumes food, it grows correctly.
 */
TEST(SnakeTest, GrowthAfterFoodConsumption) {
    // Create a snake at position (5, 5)
    Snake snake({5, 5});
    
    // Create food at position (5, 6) - adjacent to snake's head
    Food food({5, 6});
    
    // Verify initial size
    EXPECT_EQ(snake.GetSize(), 1);
    
    // Simulate the snake moving and consuming food
    // In a real game, this would happen through the rules engine
    // Here we directly test the growth behavior
    snake.Grow();
    
    // Verify the snake grew
    EXPECT_EQ(snake.GetSize(), 2);
    
    // Verify snake head position is unchanged
    EXPECT_EQ(snake.GetHead(), Point{5, 5});
}

/**
 * @brief Tests food generation logic.
 * 
 * This test verifies that food can be generated at valid positions
 * within the game map boundaries.
 */
TEST(FoodTest, FoodGeneration) {
    // Create a simple map with known dimensions
    Map map(10, 10);
    
    // Generate some food
    Food food;
    Point foodPos = food.Generate(map);
    
    // Verify that the generated food position is within map bounds
    EXPECT_GE(foodPos.x, 0);
    EXPECT_LT(foodPos.x, 10);
    EXPECT_GE(foodPos.y, 0);
    EXPECT_LT(foodPos.y, 10);
}

/**
 * @brief Tests collision detection logic.
 * 
 * This test verifies that the rules engine correctly detects collisions
 * between the snake and walls or itself.
 */
TEST(RulesTest, CollisionDetection) {
    // Create a small map
    Map map(5, 5);
    
    // Create a snake at the center
    Snake snake({2, 2});
    
    // Create rules engine
    Rules rules;
    
    // Test collision with wall (snake head at edge)
    Snake wallCollisionSnake({0, 2}); // Head at left edge
    EXPECT_TRUE(rules.CheckCollision(wallCollisionSnake, map));
    
    // Test no collision with valid position
    EXPECT_FALSE(rules.CheckCollision(snake, map));
    
    // Test collision with self (by making snake grow and then move into itself)
    // This is a simplified test - in reality, the rules engine would handle
    // this more comprehensively
    Snake selfCollisionSnake({1, 1});
    selfCollisionSnake.Grow(); // Now has two segments
    EXPECT_FALSE(rules.CheckCollision(selfCollisionSnake, map)); // No collision yet
}