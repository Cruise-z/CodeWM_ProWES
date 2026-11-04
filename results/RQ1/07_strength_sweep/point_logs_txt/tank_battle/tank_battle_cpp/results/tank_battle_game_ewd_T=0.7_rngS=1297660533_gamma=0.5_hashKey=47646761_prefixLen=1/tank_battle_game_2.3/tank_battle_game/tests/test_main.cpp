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

// Test tank movement and firing behavior
TEST(TankTest, TankMovementAndFiring) {
  Tank tank;
  
  // Test initial position
  auto pos = tank.get_position();
  EXPECT_EQ(pos.x, 0);
  EXPECT_EQ(pos.y, 0);
  
  // Test movement
  tank.move(10, 20);
  pos = tank.get_position();
  EXPECT_EQ(pos.x, 10);
  EXPECT_EQ(pos.y, 20);
  
  // Test firing - should create a projectile
  auto projectile = tank.fire();
  EXPECT_NE(projectile, nullptr);
}

// Test projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovementAndCollision) {
  Projectile projectile(0, 0);
  
  // Test initial position
  auto pos = projectile.get_position();
  EXPECT_EQ(pos.x, 0);
  EXPECT_EQ(pos.y, 0);
  
  // Test movement
  projectile.move(5, 5);
  pos = projectile.get_position();
  EXPECT_EQ(pos.x, 5);
  EXPECT_EQ(pos.y, 5);
  
  // Test collision detection with target at (5, 5)
  bool hit = projectile.check_collision(5, 5);
  EXPECT_TRUE(hit);
  
  // Test collision detection with different target
  hit = projectile.check_collision(0, 0);
  EXPECT_FALSE(hit);
}

}  // namespace