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
  // The actual game loop logic is tested in other more detailed tests
  EXPECT_NO_THROW(game_engine.run());
}

// Test one small core rule - verify that the scoring system correctly updates
TEST(ScoreTest, ScoreUpdatesCorrectly) {
  Score score;
  
  // Initially score should be zero
  EXPECT_EQ(score.get_score(), 0);
  
  // After destroying one tank, score should increase by 100
  score.update(100);
  EXPECT_EQ(score.get_score(), 100);
  
  // After destroying another tank, score should be 200
  score.update(100);
  EXPECT_EQ(score.get_score(), 200);
}

// Test tank movement functionality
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
}

// Test projectile movement and collision detection
TEST(ProjectileTest, ProjectileMovementAndCollision) {
  Projectile projectile(0, 0);
  
  // Verify initial position
  EXPECT_EQ(projectile.get_x(), 0);
  EXPECT_EQ(projectile.get_y(), 0);
  
  // Move projectile
  projectile.move();
  EXPECT_EQ(projectile.get_x(), 1);  // Assuming default movement is right
  EXPECT_EQ(projectile.get_y(), 0);
  
  // Test collision detection (should not collide with anything at origin)
  bool collision = projectile.check_collision(0, 0);
  EXPECT_FALSE(collision);
  
  // Test collision when projectile is at same position as target
  collision = projectile.check_collision(1, 0);
  EXPECT_TRUE(collision);
}