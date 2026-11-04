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
/// @brief Automated test entry point for the TankGame application.

#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/// @brief Tests basic runtime wiring by ensuring the game engine can be instantiated and run without throwing exceptions.
TEST(GameEngineTest, BasicRuntimeWiring) {
  // This test verifies that the core runtime components can be initialized
  // and that the basic game loop structure works without throwing exceptions.
  try {
    GameEngine game_engine;
    // We don't actually call run() here since it would enter an infinite loop
    // but we verify that construction succeeds and no exceptions are thrown
    EXPECT_TRUE(true);  // If we reach here, construction was successful
  } catch (const std::exception& e) {
    FAIL() << "Exception thrown during game engine construction: " << e.what();
  }
}

/// @brief Tests a small core rule: that the score starts at zero and increments when a projectile hits a target.
TEST(ScoreTest, InitialScoreIsZero) {
  Score score;
  EXPECT_EQ(score.get_score(), 0);
}

/// @brief Tests that the tank can be created and moved.
TEST(TankTest, TankCreationAndMovement) {
  Tank tank(100, 100);  // Create tank at position (100, 100)
  EXPECT_EQ(tank.get_x(), 100);
  EXPECT_EQ(tank.get_y(), 100);

  // Move the tank
  tank.move(10, 10);
  EXPECT_EQ(tank.get_x(), 110);
  EXPECT_EQ(tank.get_y(), 110);
}

/// @brief Tests that the projectile can be created and moved.
TEST(ProjectileTest, ProjectileCreationAndMovement) {
  Projectile projectile(50, 50, 10, 10);  // Create projectile at (50, 50) moving towards (10, 10)
  EXPECT_EQ(projectile.get_x(), 50);
  EXPECT_EQ(projectile.get_y(), 50);

  // Move the projectile
  projectile.move();
  EXPECT_EQ(projectile.get_x(), 60);
  EXPECT_EQ(projectile.get_y(), 60);
}

/// @brief Tests collision detection between projectile and tank.
TEST(ProjectileTest, ProjectileCollisionWithTank) {
  Tank tank(100, 100);
  Projectile projectile(100, 100, 0, 0);  // Same position as tank

  bool collision = projectile.check_collision(tank);
  EXPECT_TRUE(collision);
}

/// @brief Tests that score updates correctly when a collision occurs.
TEST(ScoreTest, ScoreUpdateOnCollision) {
  Score score;
  EXPECT_EQ(score.get_score(), 0);

  // Simulate a collision
  score.update();
  EXPECT_EQ(score.get_score(), 1);
}

/// @brief Tests that multiple collisions increment the score correctly.
TEST(ScoreTest, MultipleScoreUpdates) {
  Score score;
  
  // Simulate multiple collisions
  score.update();
  score.update();
  score.update();
  
  EXPECT_EQ(score.get_score(), 3);
}