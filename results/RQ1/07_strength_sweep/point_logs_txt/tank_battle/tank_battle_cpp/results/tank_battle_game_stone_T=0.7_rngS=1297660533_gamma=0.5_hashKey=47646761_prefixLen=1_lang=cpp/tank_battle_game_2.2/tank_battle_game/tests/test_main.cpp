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
TEST(GameEngineTest, CanInstantiateGameEngine) {
  GameEngine game_engine;
  EXPECT_NE(&game_engine, nullptr);
}

// Test core rule: scoring system updates correctly
TEST(ScoreTest, ScoreUpdatesCorrectly) {
  Score score;
  EXPECT_EQ(score.get_score(), 0);

  // Simulate destroying one tank
  score.update(1);
  EXPECT_EQ(score.get_score(), 100);

  // Simulate destroying another tank
  score.update(1);
  EXPECT_EQ(score.get_score(), 200);
}

// Test tank movement and firing behavior
TEST(TankTest, TankMovementAndFiring) {
  Tank tank;
  
  // Test initial position
  auto pos = tank.get_position();
  EXPECT_EQ(pos.x, 0.0f);
  EXPECT_EQ(pos.y, 0.0f);
  
  // Test movement
  tank.move(10.0f, 20.0f);
  pos = tank.get_position();
  EXPECT_EQ(pos.x, 10.0f);
  EXPECT_EQ(pos.y, 20.0f);
  
  // Test firing - should create a projectile
  auto projectile = tank.fire();
  EXPECT_NE(projectile, nullptr);
}

// Test projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovementAndCollision) {
  // Create a projectile at origin moving right
  Projectile projectile(0.0f, 0.0f, 1.0f, 0.0f);
  
  // Test initial position
  auto pos = projectile.get_position();
  EXPECT_EQ(pos.x, 0.0f);
  EXPECT_EQ(pos.y, 0.0f);
  
  // Move projectile
  projectile.move();
  pos = projectile.get_position();
  EXPECT_EQ(pos.x, 1.0f);  // Moved 1 unit right
  EXPECT_EQ(pos.y, 0.0f);
  
  // Test collision detection - no collision at this point
  EXPECT_FALSE(projectile.check_collision(0.0f, 0.0f));
  
  // Test collision when at same position
  EXPECT_TRUE(projectile.check_collision(1.0f, 0.0f));
}

}  // namespace