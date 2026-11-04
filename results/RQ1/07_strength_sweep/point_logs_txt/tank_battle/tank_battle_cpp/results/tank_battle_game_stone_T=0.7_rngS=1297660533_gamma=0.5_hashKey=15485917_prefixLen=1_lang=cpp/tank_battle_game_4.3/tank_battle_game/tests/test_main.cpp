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
    // Since run() is a void method, we just ensure it doesn't throw
    game_engine.run();
  } catch (const std::exception& e) {
    FAIL() << "Unexpected exception thrown during basic runtime wiring test: " << e.what();
  }
}

/// @brief Tests a small core rule: projectile collision detection and scoring.
TEST(ProjectileTest, CollisionDetectionAndScoring) {
  // Create a simple scenario to test projectile collision logic
  Tank tank;
  Projectile projectile;
  Score score;

  // Move tank to a position where projectile might hit it
  tank.move(10, 10);
  
  // Fire projectile from tank towards target
  projectile = tank.fire(15, 15);

  // Move projectile to simulate its trajectory
  projectile.move();

  // Check if projectile collides with tank
  bool collision = projectile.check_collision(tank);

  // Verify that collision was detected
  EXPECT_TRUE(collision);

  // Update score based on collision
  score.update(1);  // 1 tank destroyed

  // Verify score was updated correctly
  EXPECT_EQ(score.get_score(), 1);
}