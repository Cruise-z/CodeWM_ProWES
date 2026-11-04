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
    SUCCEED();
  } catch (const std::exception& e) {
    FAIL() << "Exception thrown during game engine instantiation: " << e.what();
  }
}

/// @brief Tests a small core rule: that the score updates correctly when a projectile hits a target.
TEST(ScoreTest, UpdateScoreOnHit) {
  // Create a score instance
  Score score;
  
  // Verify initial score is zero
  EXPECT_EQ(score.get_score(), 0);
  
  // Update score (simulating a hit)
  score.update(100);
  
  // Verify score was updated correctly
  EXPECT_EQ(score.get_score(), 100);
  
  // Update score again
  score.update(50);
  
  // Verify cumulative score
  EXPECT_EQ(score.get_score(), 150);
}

/// @brief Tests tank movement logic by verifying basic movement functionality.
TEST(TankTest, BasicMovement) {
  // Create a tank instance
  Tank tank;
  
  // Verify initial position (assuming default values)
  EXPECT_EQ(tank.get_x(), 0);
  EXPECT_EQ(tank.get_y(), 0);
  
  // Move the tank
  tank.move(10, 20);
  
  // Verify new position
  EXPECT_EQ(tank.get_x(), 10);
  EXPECT_EQ(tank.get_y(), 20);
}

/// @brief Tests projectile creation and movement.
TEST(ProjectileTest, BasicMovementAndCreation) {
  // Create a projectile
  Projectile projectile(0, 0, 5, 5);
  
  // Verify initial position
  EXPECT_EQ(projectile.get_x(), 0);
  EXPECT_EQ(projectile.get_y(), 0);
  
  // Move the projectile
  projectile.move();
  
  // Verify new position after movement
  EXPECT_EQ(projectile.get_x(), 5);
  EXPECT_EQ(projectile.get_y(), 5);
}

/// @brief Tests collision detection between projectile and target.
TEST(ProjectileTest, CollisionDetection) {
  // Create a projectile
  Projectile projectile(10, 10, 0, 0);
  
  // Create a target (tank) at same position
  Tank target(10, 10);
  
  // Verify they collide
  EXPECT_TRUE(projectile.check_collision(target));
  
  // Move target away
  target.move(15, 15);
  
  // Verify they don't collide
  EXPECT_FALSE(projectile.check_collision(target));
}

int main(int argc, char **argv) {
  ::testing::InitGoogleTest(&argc, argv);
  return RUN_ALL_TESTS();
}