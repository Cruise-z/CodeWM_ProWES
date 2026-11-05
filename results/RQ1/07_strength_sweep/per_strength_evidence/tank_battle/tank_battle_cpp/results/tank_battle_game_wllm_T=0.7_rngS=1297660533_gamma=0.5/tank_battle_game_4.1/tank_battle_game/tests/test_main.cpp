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
  // Just ensure we can create and run the game engine without exceptions
  // The actual game loop logic is tested in other components
  ASSERT_NO_THROW(game_engine.run());
}

/// @brief Tests one small core rule: Score update functionality
TEST(ScoreTest, UpdateScore) {
  Score score;
  
  // Initially score should be zero
  EXPECT_EQ(score.get_score(), 0);
  
  // After updating score
  score.update(10);
  EXPECT_EQ(score.get_score(), 10);
  
  // After updating again
  score.update(5);
  EXPECT_EQ(score.get_score(), 15);
}

/// @brief Tests Tank movement functionality
TEST(TankTest, MoveTank) {
  Tank tank;
  
  // Test initial position
  EXPECT_EQ(tank.get_x(), 0);
  EXPECT_EQ(tank.get_y(), 0);
  
  // Move tank
  tank.move(10, 20);
  
  // Verify new position
  EXPECT_EQ(tank.get_x(), 10);
  EXPECT_EQ(tank.get_y(), 20);
}

/// @brief Tests Projectile creation and basic properties
TEST(ProjectileTest, CreateProjectile) {
  Projectile projectile(5, 5);
  
  // Verify initial position
  EXPECT_EQ(projectile.get_x(), 5);
  EXPECT_EQ(projectile.get_y(), 5);
  
  // Move projectile
  projectile.move(2, 3);
  
  // Verify new position
  EXPECT_EQ(projectile.get_x(), 7);
  EXPECT_EQ(projectile.get_y(), 8);
}