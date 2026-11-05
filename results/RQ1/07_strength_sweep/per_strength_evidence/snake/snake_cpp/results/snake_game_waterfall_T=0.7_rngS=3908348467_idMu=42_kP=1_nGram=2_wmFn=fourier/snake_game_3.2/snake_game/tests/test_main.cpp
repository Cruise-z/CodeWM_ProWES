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

// Test basic runtime wiring
TEST(GameTest, BasicWiring) {
  Game game;
  // Just verify the game can be constructed and Run method can be called
  // without throwing exceptions
  EXPECT_NO_THROW(game.Run());
}

// Test one small core rule
TEST(RulesTest, CollisionDetection) {
  // Create a simple map
  Map map(10, 10);
  
  // Create a snake at position (5, 5)
  Snake snake;
  snake.SetPosition({5, 5});
  
  // Create food at position (6, 5)
  Food food;
  food.SetPosition({6, 5});
  
  // Create rules instance
  Rules rules;
  
  // Verify no collision initially
  EXPECT_FALSE(rules.CheckCollision(snake, map));
  
  // Move snake to food position
  snake.Move(Direction::RIGHT);
  
  // Verify collision detected
  EXPECT_TRUE(rules.CheckCollision(snake, map));
  
  // Verify food consumption
  EXPECT_TRUE(rules.CheckFoodConsumption(snake, food));
  
  // Grow snake after food consumption
  snake.Grow();
  
  // Verify snake size increased
  EXPECT_EQ(snake.GetSize(), 2);
}