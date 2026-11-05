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
  GameEngine game_engine;
  EXPECT_NE(&game_engine, nullptr);
}

// Test core rule: score updates when projectile hits tank
TEST(ScoreTest, ScoreUpdatesOnHit) {
  Score score;
  EXPECT_EQ(score.get_score(), 0);
  
  // Simulate a hit
  score.update(true);  // true = hit
  EXPECT_EQ(score.get_score(), 100);
  
  score.update(true);
  EXPECT_EQ(score.get_score(), 200);
  
  // Miss should not change score
  score.update(false);
  EXPECT_EQ(score.get_score(), 200);
}

// Test tank movement and firing behavior
TEST(TankTest, TankMovementAndFiring) {
  Tank tank;
  EXPECT_EQ(tank.get_position(), 0);
  
  // Move tank right
  tank.move(1);
  EXPECT_EQ(tank.get_position(), 1);
  
  // Move tank left
  tank.move(-1);
  EXPECT_EQ(tank.get_position(), 0);
  
  // Fire projectile
  auto projectile = tank.fire();
  EXPECT_NE(projectile, nullptr);
  EXPECT_EQ(projectile->get_position(), 0);
}

// Test projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovementAndCollision) {
  Projectile projectile(0);
  EXPECT_EQ(projectile.get_position(), 0);
  
  // Move projectile
  projectile.move();
  EXPECT_EQ(projectile.get_position(), 1);
  
  projectile.move();
  EXPECT_EQ(projectile.get_position(), 2);
  
  // Check collision with tank at position 2
  bool hit = projectile.check_collision(2);
  EXPECT_TRUE(hit);
  
  // Check collision with tank at position 5
  hit = projectile.check_collision(5);
  EXPECT_FALSE(hit);
}

}  // namespace