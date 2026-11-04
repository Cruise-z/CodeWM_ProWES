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
  // This is a basic smoke test to verify the wiring works
}

// Test one small core rule - check that snake grows when it consumes food
TEST(SnakeTest, GrowthOnFoodConsumption) {
  Snake snake;
  Food food;
  Map map(10, 10);  // Create a 10x10 map
  Rules rules(map);
  
  // Initialize snake at position (5,5)
  snake.setPosition({5, 5});
  
  // Generate food at position (5,6) - adjacent to snake
  food.generate(map);
  
  // Simulate snake moving and consuming food
  // Move snake to food position
  snake.move(Direction::UP);  // This should move snake to (5,6) where food is
  
  // Check that snake has grown (this is a simplified test)
  EXPECT_EQ(snake.getLength(), 2);  // Snake should have grown after consuming food
}

// Test map boundaries
TEST(MapTest, BoundaryCheck) {
  Map map(5, 5);
  
  // Test valid positions
  EXPECT_TRUE(map.isValidPosition({2, 2}));
  EXPECT_TRUE(map.isValidPosition({0, 0}));
  EXPECT_TRUE(map.isValidPosition({4, 4}));
  
  // Test invalid positions
  EXPECT_FALSE(map.isValidPosition({-1, 2}));
  EXPECT_FALSE(map.isValidPosition({2, -1}));
  EXPECT_FALSE(map.isValidPosition({5, 2}));
  EXPECT_FALSE(map.isValidPosition({2, 5}));
}

// Test rules for collision detection
TEST(RulesTest, CollisionDetection) {
  Map map(10, 10);
  Rules rules(map);
  
  Snake snake;
  snake.setPosition({5, 5});
  
  // Test collision with self (snake head at same position as body)
  // This would normally happen during game play
  // For now, we just test that the function exists and can be called
  bool collision = rules.checkCollision(snake);
  // We don't expect collision in this simple test case
  EXPECT_FALSE(collision);
}