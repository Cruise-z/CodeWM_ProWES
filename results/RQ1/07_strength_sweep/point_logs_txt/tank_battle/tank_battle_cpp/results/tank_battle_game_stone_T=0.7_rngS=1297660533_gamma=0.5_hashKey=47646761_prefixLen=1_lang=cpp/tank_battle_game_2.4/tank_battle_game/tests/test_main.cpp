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
  EXPECT_NO_THROW(game_engine.run());
}

// Test core rule: Score updates when projectile hits target
TEST(ScoreTest, ScoreUpdatesOnHit) {
  Score score;
  EXPECT_EQ(score.get_score(), 0);
  
  // Simulate a hit
  score.update(true);  // true = hit
  EXPECT_EQ(score.get_score(), 100);
  
  score.update(true);
  EXPECT_EQ(score.get_score(), 200);
}

// Test core rule: Tank can fire projectile
TEST(TankTest, TankFiresProjectile) {
  Tank tank;
  auto projectile = tank.fire();
  
  EXPECT_NE(projectile, nullptr);
  EXPECT_TRUE(projectile->is_active());
}

// Test core rule: Projectile moves and detects collision
TEST(ProjectileTest, ProjectileMovesAndCollides) {
  Projectile projectile;
  EXPECT_TRUE(projectile.is_active());
  
  // Move projectile
  projectile.move();
  EXPECT_TRUE(projectile.is_active());
  
  // Simulate collision
  projectile.check_collision();
  EXPECT_FALSE(projectile.is_active());
}

}  // namespace