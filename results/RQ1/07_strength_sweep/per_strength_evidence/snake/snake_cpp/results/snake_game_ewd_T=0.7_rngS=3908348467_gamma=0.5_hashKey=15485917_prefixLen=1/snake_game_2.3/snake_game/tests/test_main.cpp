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
    // Note: This is a basic test - more comprehensive testing would require
    // mocking or other techniques to avoid actual game execution
    EXPECT_NO_THROW(game.run());
}

/**
 * @brief Tests a small core rule: snake collision detection.
 * 
 * This test verifies that the game correctly detects when the snake
 * collides with itself.
 */
TEST(RulesTest, SnakeCollisionDetection) {
    // Create a simple map
    Map map(10, 10);
    
    // Create a snake at position (5,5)
    Snake snake({5, 5});
    
    // Create rules
    Rules rules;
    
    // Move the snake to a new position (5,6)
    snake.move(Direction::UP);
    
    // Check if collision occurs - should be false initially
    EXPECT_FALSE(rules.check_collision(snake, map));
    
    // Move the snake back to its original position (5,5) - this creates a self-collision
    snake.move(Direction::DOWN);
    
    // Check if collision occurs - should now be true
    EXPECT_TRUE(rules.check_collision(snake, map));
}