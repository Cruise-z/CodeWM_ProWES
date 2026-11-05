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
  // and that the basic game loop structure works without throwing exceptions
  try {
    GameEngine game_engine;
    // We don't actually call run() here since it would enter an infinite loop
    // but we verify that construction succeeds
    EXPECT_TRUE(true);  // If we get here, construction succeeded
  } catch (...) {
    FAIL() << "GameEngine construction threw an exception";
  }
}

/// @brief Tests a small core rule: projectile collision detection.
TEST(ProjectileTest, CollisionDetection) {
  // Create a projectile and test its collision detection logic
  Projectile projectile(10.0f, 10.0f, 1.0f, 0.0f);
  
  // Test case 1: No collision with a tank at different position
  Tank tank(5.0f, 5.0f);
  EXPECT_FALSE(projectile.check_collision(tank));
  
  // Test case 2: Collision with a tank at same position
  Tank tank_at_same_position(10.0f, 10.0f);
  EXPECT_TRUE(projectile.check_collision(tank_at_same_position));
}

/// @brief Tests scoring functionality.
TEST(ScoreTest, UpdateScore) {
  // Create a score object and test updating it
  Score score;
  
  // Initially score should be zero
  EXPECT_EQ(score.get_score(), 0);
  
  // Update score by destroying one tank
  score.update(1);
  EXPECT_EQ(score.get_score(), 100);
  
  // Update score again
  score.update(1);
  EXPECT_EQ(score.get_score(), 200);
}

/// @brief Tests tank movement logic.
TEST(TankTest, Movement) {
  // Create a tank and test its movement
  Tank tank(0.0f, 0.0f);
  
  // Move the tank and verify new position
  tank.move(5.0f, 5.0f);
  EXPECT_FLOAT_EQ(tank.get_x(), 5.0f);
  EXPECT_FLOAT_EQ(tank.get_y(), 5.0f);
}

/// @brief Tests tank firing logic.
TEST(TankTest, Firing) {
  // Create a tank and fire a projectile
  Tank tank(10.0f, 10.0f);
  
  // Fire projectile and verify it was created
  auto projectile = tank.fire(1.0f, 0.0f);
  
  // Verify projectile properties
  EXPECT_FLOAT_EQ(projectile.get_x(), 10.0f);
  EXPECT_FLOAT_EQ(projectile.get_y(), 10.0f);
  EXPECT_FLOAT_EQ(projectile.get_vx(), 1.0f);
  EXPECT_FLOAT_EQ(projectile.get_vy(), 0.0f);
}

/// @brief Tests projectile movement logic.
TEST(ProjectileTest, Movement) {
  // Create a projectile and test movement
  Projectile projectile(0.0f, 0.0f, 1.0f, 1.0f);
  
  // Move the projectile and verify new position
  projectile.move();
  EXPECT_FLOAT_EQ(projectile.get_x(), 1.0f);
  EXPECT_FLOAT_EQ(projectile.get_y(), 1.0f);
}

/// @brief Tests that all core modules can be compiled and linked correctly.
TEST(CoreModulesTest, CompilationAndLinking) {
  // This test ensures that all core modules compile and link together properly
  // by including their headers and creating instances
  
  GameEngine engine;
  Tank tank(0.0f, 0.0f);
  Projectile projectile(0.0f, 0.0f, 0.0f, 0.0f);
  Score score;
  
  // If we reach here, all modules were successfully included and linked
  EXPECT_TRUE(true);
}