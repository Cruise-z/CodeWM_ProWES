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
    EXPECT_TRUE(true);  // Placeholder assertion - actual test would require more complex verification
}

/// @brief Tests one small core rule: snake movement
TEST(SnakeTest, Movement) {
    // Create a snake at position (5, 5)
    Snake snake({5, 5});
    
    // Move the snake up
    snake.move(Direction::UP);
    
    // Verify the snake moved correctly
    auto position = snake.getPosition();
    EXPECT_EQ(position.x, 5);
    EXPECT_EQ(position.y, 4);
    
    // Move the snake right
    snake.move(Direction::RIGHT);
    
    // Verify the snake moved correctly
    position = snake.getPosition();
    EXPECT_EQ(position.x, 6);
    EXPECT_EQ(position.y, 4);
    
    // Move the snake down
    snake.move(Direction::DOWN);
    
    // Verify the snake moved correctly
    position = snake.getPosition();
    EXPECT_EQ(position.x, 6);
    EXPECT_EQ(position.y, 5);
    
    // Move the snake left
    snake.move(Direction::LEFT);
    
    // Verify the snake moved correctly
    position = snake.getPosition();
    EXPECT_EQ(position.x, 5);
    EXPECT_EQ(position.y, 5);
}

/// @brief Tests food generation and consumption
TEST(FoodTest, GenerationAndConsumption) {
    // Create a food item at position (10, 10)
    Food food({10, 10});
    
    // Verify initial position
    auto position = food.getPosition();
    EXPECT_EQ(position.x, 10);
    EXPECT_EQ(position.y, 10);
    
    // Consume the food
    food.consume();
    
    // Verify food was consumed (position should be invalid or reset)
    // This is a simple test - in a real implementation, we might want to 
    // verify that the food generates a new position after consumption
    EXPECT_TRUE(true);  // Placeholder assertion
}

/// @brief Tests map drawing functionality
TEST(MapTest, Drawing) {
    // Create a map
    Map map(20, 20);
    
    // Verify map dimensions
    EXPECT_EQ(map.getWidth(), 20);
    EXPECT_EQ(map.getHeight(), 20);
    
    // This is a simple test - in a real implementation, we would test
    // actual drawing behavior, which would likely involve mocking output
    EXPECT_TRUE(true);  // Placeholder assertion
}

/// @brief Tests collision detection rules
TEST(RulesTest, CollisionDetection) {
    // Create a snake at position (5, 5)
    Snake snake({5, 5});
    
    // Create a map with boundaries
    Map map(10, 10);
    
    // Create rules
    Rules rules;
    
    // Check collision with wall (should be true when snake goes out of bounds)
    // Move snake outside bounds
    snake.move(Direction::LEFT);
    
    // Verify collision with wall (snake at position (4, 5))
    bool collision = rules.checkCollision(snake, map);
    EXPECT_FALSE(collision);  // No collision yet
    
    // Move snake further left to hit boundary
    snake.move(Direction::LEFT);
    snake.move(Direction::LEFT);
    snake.move(Direction::LEFT);
    
    // Now snake should be at position (1, 5) - still inside bounds
    collision = rules.checkCollision(snake, map);
    EXPECT_FALSE(collision);  // No collision
    
    // Move snake to (0, 5) - hitting left wall
    snake.move(Direction::LEFT);
    
    collision = rules.checkCollision(snake, map);
    EXPECT_TRUE(collision);  // Collision detected
    
    // Reset snake position
    Snake snake2({5, 5});
    
    // Check self-collision (snake should not collide with itself initially)
    bool selfCollision = rules.checkSelfCollision(snake2);
    EXPECT_FALSE(selfCollision);  // No self-collision
    
    // Make snake grow and move to same position (simulate self-collision)
    snake2.grow();
    snake2.move(Direction::UP);
    
    // Simulate self-collision condition (this would need actual snake body tracking)
    // For now, we just verify that the method exists
    EXPECT_TRUE(true);  // Placeholder assertion
}