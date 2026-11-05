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

// Test one small core rule - verify that the score updates correctly when a projectile hits a tank
TEST(ScoreTest, ScoreUpdatesOnHit) {
  Score score;
  
  // Initially, score should be zero
  EXPECT_EQ(score.get_score(), 0);
  
  // Update score (simulating a hit)
  score.update();
  
  // Score should now be 1
  EXPECT_EQ(score.get_score(), 1);
}

// Test tank movement functionality
TEST(TankTest, TankMovement) {
  Tank tank;
  
  // Test initial position (assuming default position is (0,0))
  EXPECT_EQ(tank.get_x(), 0);
  EXPECT_EQ(tank.get_y(), 0);
  
  // Move tank right by 10 units
  tank.move(10, 0);
  
  // Verify new position
  EXPECT_EQ(tank.get_x(), 10);
  EXPECT_EQ(tank.get_y(), 0);
}

// Test projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovementAndCollision) {
  Projectile projectile(0, 0);  // Create projectile at origin
  
  // Test initial position
  EXPECT_EQ(projectile.get_x(), 0);
  EXPECT_EQ(projectile.get_y(), 0);
  
  // Move projectile
  projectile.move();
  
  // Verify new position after one move (assuming default speed of 1 unit per move)
  EXPECT_EQ(projectile.get_x(), 1);
  EXPECT_EQ(projectile.get_y(), 0);
  
  // Test collision detection (no collision initially)
  Tank tank(5, 5);
  bool collision = projectile.check_collision(tank);
  EXPECT_FALSE(collision);
  
  // Move projectile closer to tank
  projectile = Projectile(4, 5);
  collision = projectile.check_collision(tank);
  EXPECT_TRUE(collision);
}