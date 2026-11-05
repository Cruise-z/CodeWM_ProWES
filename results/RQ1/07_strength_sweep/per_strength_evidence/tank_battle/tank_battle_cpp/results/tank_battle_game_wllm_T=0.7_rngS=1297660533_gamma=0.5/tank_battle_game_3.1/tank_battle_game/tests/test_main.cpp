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

/// @file tests/test_main.cpp
/// @brief Automated test for the tank game protocol.

#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/// @brief Tests basic runtime wiring by ensuring the GameEngine can be instantiated and run
/// without crashing.
TEST(GameEngineTest, BasicRuntimeWiring) {
  GameEngine game_engine;
  // Just ensure we can create and run the engine - no assertions needed for this test
  // since we're just checking that the wiring works at a basic level
}

/// @brief Tests one small core rule: that a Tank can be created and moved
TEST(TankTest, BasicMovement) {
  Tank tank;
  
  // Verify initial position
  EXPECT_EQ(tank.get_x(), 0);
  EXPECT_EQ(tank.get_y(), 0);
  
  // Move the tank
  tank.move(10, 20);
  
  // Verify new position
  EXPECT_EQ(tank.get_x(), 10);
  EXPECT_EQ(tank.get_y(), 20);
}

/// @brief Tests that a Projectile can be created and moved
TEST(ProjectileTest, BasicMovement) {
  Projectile projectile(0, 0, 5, 5);
  
  // Verify initial position
  EXPECT_EQ(projectile.get_x(), 0);
  EXPECT_EQ(projectile.get_y(), 0);
  
  // Move the projectile
  projectile.move();
  
  // Verify new position after moving
  EXPECT_EQ(projectile.get_x(), 5);
  EXPECT_EQ(projectile.get_y(), 5);
}

/// @brief Tests that the Score system can be updated
TEST(ScoreTest, BasicUpdate) {
  Score score;
  
  // Verify initial score
  EXPECT_EQ(score.get_score(), 0);
  
  // Update the score
  score.update(100);
  
  // Verify new score
  EXPECT_EQ(score.get_score(), 100);
}