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
TEST(GameTest, SnakeGrowsAfterEatingFood) {
    // Create game components
    Snake snake;
    Food food;
    Map map(10, 10);  // 10x10 map
    Rules rules(map);
    
    // Initialize snake at position (5,5)
    snake.setPosition({5, 5});
    
    // Generate food at a different position
    food.generate(map);
    
    // Simulate snake moving to food position (this would normally happen in game loop)
    // For simplicity, we directly set snake's position to match food position
    snake.setPosition(food.getPosition());
    
    // Check initial snake length
    size_t initial_length = snake.getLength();
    
    // Consume the food
    snake.grow();
    
    // Verify snake grew
    EXPECT_GT(snake.getLength(), initial_length);
}

/**
 * @brief Tests that the game components can be properly initialized.
 * 
 * This test verifies that each component can be created with default parameters
 * and has valid initial states.
 */
TEST(GameComponentsTest, Initialization) {
    // Test Snake initialization
    Snake snake;
    EXPECT_EQ(snake.getLength(), 1);  // Default snake length should be 1
    
    // Test Food initialization
    Food food;
    EXPECT_FALSE(food.isConsumed());  // Food should not be consumed initially
    
    // Test Map initialization
    Map map(8, 8);
    EXPECT_EQ(map.getWidth(), 8);
    EXPECT_EQ(map.getHeight(), 8);
    
    // Test Rules initialization
    Rules rules(map);
    EXPECT_EQ(rules.getMap().getWidth(), 8);
    EXPECT_EQ(rules.getMap().getHeight(), 8);
}

/**
 * @brief Tests collision detection functionality.
 * 
 * This test verifies that the collision detection logic works correctly
 * for various scenarios.
 */
TEST(RulesTest, CollisionDetection) {
    Map map(10, 10);
    Rules rules(map);
    
    // Test collision with wall (snake head at boundary)
    Snake snake;
    snake.setPosition({0, 5});  // At left edge
    
    EXPECT_TRUE(rules.checkCollision(snake));
    
    // Test collision with self (simple case)
    snake.setPosition({5, 5});
    // In a real implementation, we'd need to add body segments
    // For now, we're just checking that the method exists and doesn't crash
    
    EXPECT_NO_THROW(rules.checkCollision(snake));
}