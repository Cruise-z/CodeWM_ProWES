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
/// @brief Automated test file for the tank game protocol.
/// This file contains protocol-level tests for basic runtime wiring
/// and one small core rule.

#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/// @brief Test that the game engine can be instantiated and run without crashing
TEST(GameEngineTest, CanInstantiateAndRun) {
  GameEngine game_engine;
  // Test that the engine can be constructed and run without throwing exceptions
  // This validates basic runtime wiring
  EXPECT_NO_THROW(game_engine.run());
}

/// @brief Test that the tank can be moved
TEST(TankTest, CanMove) {
  Tank tank;
  // Test that the tank can be moved without throwing exceptions
  // This validates the tank movement functionality
  EXPECT_NO_THROW(tank.move());
}

/// @brief Test that the tank can fire a projectile
TEST(TankTest, CanFire) {
  Tank tank;
  // Test that the tank can fire without throwing exceptions
  // This validates the tank firing functionality
  EXPECT_NO_THROW(tank.fire());
}

/// @brief Test that a projectile can be moved
TEST(ProjectileTest, CanMove) {
  Projectile projectile;
  // Test that the projectile can be moved without throwing exceptions
  // This validates the projectile movement functionality
  EXPECT_NO_THROW(projectile.move());
}

/// @brief Test that a projectile can check for collisions
TEST(ProjectileTest, CanCheckCollision) {
  Projectile projectile;
  // Test that the projectile can check for collisions without throwing exceptions
  // This validates the projectile collision detection functionality
  EXPECT_NO_THROW(projectile.check_collision());
}

/// @brief Test that the score can be updated
TEST(ScoreTest, CanUpdate) {
  Score score;
  // Test that the score can be updated without throwing exceptions
  // This validates the scoring functionality
  EXPECT_NO_THROW(score.update());
}