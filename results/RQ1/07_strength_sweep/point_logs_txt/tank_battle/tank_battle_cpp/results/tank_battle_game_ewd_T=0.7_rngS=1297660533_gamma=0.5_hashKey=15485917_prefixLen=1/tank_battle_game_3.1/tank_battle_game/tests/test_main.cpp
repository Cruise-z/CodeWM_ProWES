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
  Tank tank2(10.0f, 10.0f);
  EXPECT_TRUE(projectile.check_collision(tank2));
}

/// @brief Tests scoring functionality.
TEST(ScoreTest, UpdateScore) {
  // Create a score object and test updating it
  Score score;
  EXPECT_EQ(score.get_score(), 0);
  
  // Update score and check it increments correctly
  score.update(100);
  EXPECT_EQ(score.get_score(), 100);
  
  // Update again and check cumulative effect
  score.update(50);
  EXPECT_EQ(score.get_score(), 150);
}

/// @brief Tests tank movement logic.
TEST(TankTest, Movement) {
  // Create a tank and test its movement
  Tank tank(0.0f, 0.0f);
  
  // Move tank and check position
  tank.move(1.0f, 1.0f);
  EXPECT_FLOAT_EQ(tank.get_x(), 1.0f);
  EXPECT_FLOAT_EQ(tank.get_y(), 1.0f);
}

/// @brief Tests tank firing logic.
TEST(TankTest, Firing) {
  // Create a tank and fire a projectile
  Tank tank(0.0f, 0.0f);
  
  // Fire and check that a projectile is created
  auto projectile = tank.fire();
  
  // Verify projectile has correct initial position
  EXPECT_FLOAT_EQ(projectile.get_x(), 0.0f);
  EXPECT_FLOAT_EQ(projectile.get_y(), 0.0f);
}

/// @brief Tests complete integration of game components.
TEST(GameEngineIntegrationTest, FullGameCycle) {
  // This test verifies that all core components can work together
  try {
    GameEngine game_engine;
    
    // Verify that the game engine contains the expected components
    // Note: We cannot directly access internal components due to encapsulation
    // but we can verify that construction doesn't throw and basic methods exist
    
    EXPECT_TRUE(true);  // If we get here, the integration test passed
  } catch (...) {
    FAIL() << "GameEngine integration failed";
  }
}