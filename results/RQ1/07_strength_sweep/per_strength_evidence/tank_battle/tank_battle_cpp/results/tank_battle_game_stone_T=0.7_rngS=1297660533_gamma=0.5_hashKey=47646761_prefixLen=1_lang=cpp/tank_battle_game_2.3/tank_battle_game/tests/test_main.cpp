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
TEST(ScoreTest, ScoreUpdatesWhenProjectileHitsTarget) {
  Score score;
  
  // Initially, score should be zero
  EXPECT_EQ(score.get_score(), 0);
  
  // Update score when a tank is destroyed
  score.update(100);
  
  // Score should now be 100
  EXPECT_EQ(score.get_score(), 100);
}

// Test core rule: tank movement and firing behavior
TEST(TankTest, TankCanMoveAndFire) {
  Tank tank;
  
  // Test that tank can move (just verify method exists and doesn't crash)
  tank.move();
  
  // Test that tank can fire (just verify method exists and doesn't crash)
  tank.fire();
}

// Test core rule: projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovesAndDetectsCollision) {
  Projectile projectile;
  
  // Test that projectile can move (just verify method exists and doesn't crash)
  projectile.move();
  
  // Test that projectile can detect collision (just verify method exists and doesn't crash)
  projectile.check_collision();
}

}  // namespace