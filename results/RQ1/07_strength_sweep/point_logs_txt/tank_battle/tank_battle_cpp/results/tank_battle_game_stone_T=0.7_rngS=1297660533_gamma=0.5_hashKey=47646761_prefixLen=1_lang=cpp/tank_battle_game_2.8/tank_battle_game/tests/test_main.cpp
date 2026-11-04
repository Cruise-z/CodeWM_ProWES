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

// Test core rule: score is updated when projectile hits tank
TEST(ScoreTest, ScoreUpdatesOnHit) {
  Score score;
  EXPECT_EQ(score.get_score(), 0);
  
  // Simulate a hit
  score.update(true);  // true indicates hit
  EXPECT_EQ(score.get_score(), 100);
  
  score.update(true);
  EXPECT_EQ(score.get_score(), 200);
}

// Test tank movement and firing behavior
TEST(TankTest, TankMovementAndFiring) {
  Tank tank;
  EXPECT_NO_THROW(tank.move());
  EXPECT_NO_THROW(tank.fire());
}

// Test projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovementAndCollision) {
  Projectile projectile;
  EXPECT_NO_THROW(projectile.move());
  EXPECT_NO_THROW(projectile.check_collision());
}

}  // namespace