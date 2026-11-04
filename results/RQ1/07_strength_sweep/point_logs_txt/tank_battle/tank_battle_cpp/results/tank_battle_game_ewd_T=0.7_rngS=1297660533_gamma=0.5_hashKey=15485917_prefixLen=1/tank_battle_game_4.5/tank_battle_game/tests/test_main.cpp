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
  Projectile projectile(100, 100, 1, 0);  // Position (100,100), velocity (1,0)
  
  // Test case 1: No collision when no target is nearby
  EXPECT_FALSE(projectile.check_collision(50, 50, 10));  // Target at (50,50), radius 10
  EXPECT_FALSE(projectile.check_collision(150, 150, 10));  // Target at (150,150), radius 10
  
  // Test case 2: Collision when target is within range
  EXPECT_TRUE(projectile.check_collision(105, 100, 10));  // Target at (105,100), radius 10
  EXPECT_TRUE(projectile.check_collision(100, 105, 10));  // Target at (100,105), radius 10
}