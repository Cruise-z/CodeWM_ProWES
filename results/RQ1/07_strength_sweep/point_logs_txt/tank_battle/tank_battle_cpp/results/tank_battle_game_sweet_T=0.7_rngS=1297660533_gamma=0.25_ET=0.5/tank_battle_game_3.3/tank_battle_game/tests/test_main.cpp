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
  // Actual game logic is tested in other components
  EXPECT_NO_THROW(game_engine.run());
}

// Test one small core rule - verify that the scoring system works correctly
TEST(ScoreTest, BasicScoring) {
  Score score;
  
  // Verify initial score is zero
  EXPECT_EQ(score.get_score(), 0);
  
  // Update score
  score.update(10);
  
  // Verify score was updated
  EXPECT_EQ(score.get_score(), 10);
  
  // Update score again
  score.update(5);
  
  // Verify score was updated correctly
  EXPECT_EQ(score.get_score(), 15);
}

// Test tank movement functionality
TEST(TankTest, Movement) {
  Tank tank;
  
  // Test initial position
  EXPECT_EQ(tank.get_x(), 0);
  EXPECT_EQ(tank.get_y(), 0);
  
  // Move tank
  tank.move(10, 20);
  
  // Verify position was updated
  EXPECT_EQ(tank.get_x(), 10);
  EXPECT_EQ(tank.get_y(), 20);
}

// Test projectile creation and movement
TEST(ProjectileTest, CreationAndMovement) {
  Projectile projectile(0, 0);
  
  // Test initial position
  EXPECT_EQ(projectile.get_x(), 0);
  EXPECT_EQ(projectile.get_y(), 0);
  
  // Move projectile
  projectile.move();
  
  // Verify position was updated (assuming default movement)
  EXPECT_EQ(projectile.get_x(), 1);  // Assuming default x increment
  EXPECT_EQ(projectile.get_y(), 0);  // Assuming no y change
}