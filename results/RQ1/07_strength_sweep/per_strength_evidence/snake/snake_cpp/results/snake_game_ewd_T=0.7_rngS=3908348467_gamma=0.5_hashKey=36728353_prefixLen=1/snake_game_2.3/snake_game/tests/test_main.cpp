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

namespace {

/**
 * @brief Test case for basic runtime wiring.
 * 
 * This test verifies that the Game class can be instantiated
 * and its run method can be called without throwing exceptions.
 */
TEST(GameTest, BasicRuntimeWiring) {
  // Create a game instance
  Game game;
  
  // The test passes if no exception is thrown when calling run()
  // This validates that the basic runtime wiring works correctly
  EXPECT_NO_THROW(game.run());
}

/**
 * @brief Test case for one small core rule.
 * 
 * This test verifies the basic functionality of the game rules,
 * specifically checking that a collision is detected when the
 * snake's head collides with itself.
 */
TEST(RulesTest, SelfCollisionDetection) {
  // Create a snake at position (5, 5)
  Snake snake({5, 5});
  
  // Move the snake to position (6, 5)
  snake.move(Direction::RIGHT);
  
  // Move the snake back to position (5, 5) - this creates a self-collision
  snake.move(Direction::LEFT);
  
  // Create a map with dimensions 10x10
  Map map(10, 10);
  
  // Create rules
  Rules rules(map);
  
  // Check if collision is detected
  EXPECT_TRUE(rules.CheckCollision(snake));
}

}  // namespace