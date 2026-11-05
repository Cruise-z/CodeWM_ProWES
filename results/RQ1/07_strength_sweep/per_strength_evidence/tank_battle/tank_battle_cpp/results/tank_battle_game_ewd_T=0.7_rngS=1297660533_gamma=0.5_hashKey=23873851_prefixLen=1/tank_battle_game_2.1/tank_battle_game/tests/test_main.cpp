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
  // This test mainly ensures the class can be instantiated and method can be called
  // without crashing. The actual game logic is tested in other components.
  EXPECT_NO_THROW(game_engine.run());
}

// Test one small core rule - ensure scoring works correctly
TEST(ScoreTest, UpdateScoreWorks) {
  Score score;
  
  // Initial score should be zero
  EXPECT_EQ(score.get_score(), 0);
  
  // Update score
  score.update();
  EXPECT_EQ(score.get_score(), 1);
  
  // Update score again
  score.update();
  EXPECT_EQ(score.get_score(), 2);
}

// Test tank movement and firing functionality
TEST(TankTest, TankMovementAndFiring) {
  Tank tank;
  
  // Test that tank can move (no explicit state change expected)
  EXPECT_NO_THROW(tank.move());
  
  // Test that tank can fire (creates projectile)
  EXPECT_NO_THROW(tank.fire());
}

// Test projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovementAndCollision) {
  Projectile projectile;
  
  // Test that projectile can move
  EXPECT_NO_THROW(projectile.move());
  
  // Test that projectile can check collision
  EXPECT_NO_THROW(projectile.check_collision());
}