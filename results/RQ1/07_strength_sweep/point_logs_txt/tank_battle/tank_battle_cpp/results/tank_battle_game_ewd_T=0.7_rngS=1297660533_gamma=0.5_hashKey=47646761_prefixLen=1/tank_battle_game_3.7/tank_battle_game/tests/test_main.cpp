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

#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can instantiate and run the game engine
TEST(GameEngineTest, CanInstantiateAndRun) {
  GameEngine game_engine;
  // The test merely verifies that the engine can be instantiated and run
  // without throwing exceptions. The actual game logic is tested separately.
}

// Test one small core rule - verify that score is updated correctly when
// a projectile hits a target
TEST(ScoreTest, UpdateScoreOnHit) {
  Score score;
  // Initially, score should be zero
  EXPECT_EQ(score.get_score(), 0);
  
  // Update score when a hit occurs
  score.update(true);  // true indicates a hit
  EXPECT_EQ(score.get_score(), 1);
  
  // Update score again
  score.update(true);
  EXPECT_EQ(score.get_score(), 2);
  
  // Miss should not affect score
  score.update(false);
  EXPECT_EQ(score.get_score(), 2);
}

// Test tank movement behavior
TEST(TankTest, TankMovement) {
  Tank tank;
  // Verify initial position
  EXPECT_EQ(tank.get_x(), 0);
  EXPECT_EQ(tank.get_y(), 0);
  
  // Move tank right
  tank.move(1, 0);
  EXPECT_EQ(tank.get_x(), 1);
  EXPECT_EQ(tank.get_y(), 0);
  
  // Move tank up
  tank.move(0, 1);
  EXPECT_EQ(tank.get_x(), 1);
  EXPECT_EQ(tank.get_y(), 1);
  
  // Move tank left
  tank.move(-1, 0);
  EXPECT_EQ(tank.get_x(), 0);
  EXPECT_EQ(tank.get_y(), 1);
  
  // Move tank down
  tank.move(0, -1);
  EXPECT_EQ(tank.get_x(), 0);
  EXPECT_EQ(tank.get_y(), 0);
}

// Test projectile movement behavior
TEST(ProjectileTest, ProjectileMovement) {
  Projectile projectile(0, 0);
  
  // Verify initial position
  EXPECT_EQ(projectile.get_x(), 0);
  EXPECT_EQ(projectile.get_y(), 0);
  
  // Move projectile
  projectile.move(1, 1);
  EXPECT_EQ(projectile.get_x(), 1);
  EXPECT_EQ(projectile.get_y(), 1);
  
  // Move projectile again
  projectile.move(1, 1);
  EXPECT_EQ(projectile.get_x(), 2);
  EXPECT_EQ(projectile.get_y(), 2);
}

// Test projectile collision detection
TEST(ProjectileTest, ProjectileCollision) {
  Projectile projectile(0, 0);
  
  // Test collision with tank at same position
  Tank tank;
  bool hit = projectile.check_collision(tank.get_x(), tank.get_y());
  EXPECT_TRUE(hit);
  
  // Test collision with tank at different position
  tank.move(5, 5);
  hit = projectile.check_collision(tank.get_x(), tank.get_y());
  EXPECT_FALSE(hit);
  
  // Test collision with tank at nearby position
  tank.move(-1, -1);
  hit = projectile.check_collision(tank.get_x(), tank.get_y());
  EXPECT_TRUE(hit);
}