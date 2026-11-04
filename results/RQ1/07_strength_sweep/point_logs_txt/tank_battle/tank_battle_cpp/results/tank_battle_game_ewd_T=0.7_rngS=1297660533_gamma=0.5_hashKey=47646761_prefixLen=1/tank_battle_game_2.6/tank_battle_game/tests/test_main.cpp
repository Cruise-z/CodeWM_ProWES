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

#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <gtest/gtest.h>

namespace {

// Test basic runtime wiring - ensure we can instantiate the game engine
TEST(GameEngineTest, CanInstantiate) {
  GameEngine engine;
  EXPECT_NE(&engine, nullptr);
}

// Test basic core rule: score updates when projectile hits target
TEST(ScoreTest, ScoreUpdatesOnHit) {
  Score score;
  EXPECT_EQ(score.get_score(), 0);

  // Simulate a hit
  score.update(true);  // true = hit
  EXPECT_EQ(score.get_score(), 100);

  score.update(true);  // another hit
  EXPECT_EQ(score.get_score(), 200);
}

// Test tank movement behavior
TEST(TankTest, TankMovement) {
  Tank tank;
  EXPECT_EQ(tank.get_position(), 0);  // Default position

  tank.move(5);
  EXPECT_EQ(tank.get_position(), 5);
}

// Test projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovementAndCollision) {
  Projectile projectile(0, 10);  // Start at position 0, move at speed 10
  EXPECT_EQ(projectile.get_position(), 0);

  projectile.move();
  EXPECT_EQ(projectile.get_position(), 10);

  // Test collision with target at position 10
  bool hit = projectile.check_collision(10);
  EXPECT_TRUE(hit);
  
  // Test no collision with target at different position
  hit = projectile.check_collision(5);
  EXPECT_FALSE(hit);
}

}  // namespace