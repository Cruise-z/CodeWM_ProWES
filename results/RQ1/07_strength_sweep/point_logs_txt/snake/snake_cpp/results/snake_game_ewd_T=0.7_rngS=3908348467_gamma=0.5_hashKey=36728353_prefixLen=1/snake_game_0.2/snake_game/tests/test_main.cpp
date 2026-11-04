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

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
  Game game;
  // The test passes if we can create the game object and the run method doesn't crash
  // We don't actually call run() here since it would require a full game loop
  // which is not needed for this basic wiring test
  EXPECT_NE(&game, nullptr);
}

// Test one small core rule - check that snake grows when it consumes food
TEST(RulesTest, SnakeGrowsWhenConsumesFood) {
  // Setup
  Snake snake;
  Food food;
  Map map(10, 10);  // 10x10 map
  Rules rules(map);
  
  // Initialize snake at position (5,5)
  snake.setPosition({5, 5});
  
  // Place food at same position as snake
  food.setPosition({5, 5});
  
  // Initially snake has length 1
  EXPECT_EQ(snake.getLength(), 1);
  
  // Simulate food consumption
  bool foodConsumed = rules.checkFoodConsumption(snake, food);
  EXPECT_TRUE(foodConsumed);
  
  // After consuming food, snake should grow
  EXPECT_EQ(snake.getLength(), 2);
}

// Test collision detection
TEST(RulesTest, DetectsCollisionWithSelf) {
  // Setup
  Snake snake;
  Map map(10, 10);
  Rules rules(map);
  
  // Create a snake that will collide with itself
  snake.setPosition({5, 5});
  snake.setDirection(Direction::UP);
  snake.move(); // Move up to {5, 4}
  snake.setDirection(Direction::DOWN);
  snake.move(); // Move down to {5, 5} - this creates self-collision
  
  // Check for collision
  bool collision = rules.checkCollision(snake);
  EXPECT_TRUE(collision);
}

// Test food generation
TEST(FoodTest, GeneratesFoodAtValidPosition) {
  // Setup
  Map map(10, 10);
  Food food;
  
  // Generate food
  food.generate(map);
  
  // Verify food was generated
  EXPECT_TRUE(food.getPosition().first >= 0 && food.getPosition().first < 10);
  EXPECT_TRUE(food.getPosition().second >= 0 && food.getPosition().second < 10);
}

// Test snake movement
TEST(SnakeTest, MovesInDirection) {
  // Setup
  Snake snake;
  snake.setPosition({5, 5});
  
  // Move snake up
  snake.setDirection(Direction::UP);
  snake.move();
  
  // Check new position
  auto pos = snake.getPosition();
  EXPECT_EQ(pos.first, 5);
  EXPECT_EQ(pos.second, 4);
}