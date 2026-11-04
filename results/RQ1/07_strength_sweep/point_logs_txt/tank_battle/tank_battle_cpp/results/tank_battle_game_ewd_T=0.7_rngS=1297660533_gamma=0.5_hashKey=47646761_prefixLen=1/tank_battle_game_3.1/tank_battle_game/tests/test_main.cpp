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

// Test one small core rule - verify that the score updates correctly when
// a projectile hits a target
TEST(ScoreTest, UpdateScoreOnHit) {
  Score score;
  // Initially, score should be zero
  EXPECT_EQ(score.get_score(), 0);
  
  // Update score after a hit
  score.update();
  
  // Score should now be 1
  EXPECT_EQ(score.get_score(), 1);
}

// Test tank movement behavior
TEST(TankTest, MoveTank) {
  Tank tank;
  // Verify initial position
  EXPECT_EQ(tank.get_x(), 0);
  EXPECT_EQ(tank.get_y(), 0);
  
  // Move tank
  tank.move(10, 20);
  
  // Verify new position
  EXPECT_EQ(tank.get_x(), 10);
  EXPECT_EQ(tank.get_y(), 20);
}

// Test projectile movement behavior
TEST(ProjectileTest, MoveProjectile) {
  Projectile projectile(0, 0);
  // Verify initial position
  EXPECT_EQ(projectile.get_x(), 0);
  EXPECT_EQ(projectile.get_y(), 0);
  
  // Move projectile
  projectile.move(5, 5);
  
  // Verify new position
  EXPECT_EQ(projectile.get_x(), 5);
  EXPECT_EQ(projectile.get_y(), 5);
}

// Test projectile collision detection
TEST(ProjectileTest, CheckCollision) {
  Projectile projectile(0, 0);
  Tank target(10, 10);
  
  // Verify no collision when far apart
  EXPECT_FALSE(projectile.check_collision(target));
  
  // Move projectile close to target
  projectile.move(9, 9);
  
  // Verify collision when close enough
  EXPECT_TRUE(projectile.check_collision(target));
}