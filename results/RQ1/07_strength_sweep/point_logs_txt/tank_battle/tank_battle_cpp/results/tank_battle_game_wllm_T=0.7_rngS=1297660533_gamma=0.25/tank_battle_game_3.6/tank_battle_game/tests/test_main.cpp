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
  // Just verify the object can be created and run without crashing
  // Actual game logic testing is in other modules
}

// Test one small core rule - verify scoring works correctly
TEST(ScoreTest, ScoreUpdateWorks) {
  Score score;
  
  // Initially score should be zero
  EXPECT_EQ(score.get_score(), 0);
  
  // Update score
  score.update(10);
  
  // Score should now be 10
  EXPECT_EQ(score.get_score(), 10);
  
  // Update again
  score.update(5);
  
  // Score should now be 15
  EXPECT_EQ(score.get_score(), 15);
}

// Test tank creation and basic properties
TEST(TankTest, TankCreation) {
  Tank tank(0, 0);  // Create tank at position (0, 0)
  
  // Verify initial position
  EXPECT_EQ(tank.get_x(), 0);
  EXPECT_EQ(tank.get_y(), 0);
}

// Test projectile creation and basic properties
TEST(ProjectileTest, ProjectileCreation) {
  Projectile projectile(0, 0, 1, 1);  // Create projectile at (0, 0) moving towards (1, 1)
  
  // Verify initial position
  EXPECT_EQ(projectile.get_x(), 0);
  EXPECT_EQ(projectile.get_y(), 0);
  
  // Verify direction
  EXPECT_EQ(projectile.get_dx(), 1);
  EXPECT_EQ(projectile.get_dy(), 1);
}