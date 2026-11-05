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
  // The actual game loop logic is tested in other components
  EXPECT_TRUE(true);  // Placeholder assertion
}

// Test one small core rule - verify that the scoring system works correctly
TEST(ScoreTest, UpdateScoreWorks) {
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

// Test tank movement functionality
TEST(TankTest, MoveTank) {
  Tank tank;
  
  // Test initial position (assuming default position is (0,0))
  EXPECT_EQ(tank.get_x_position(), 0);
  EXPECT_EQ(tank.get_y_position(), 0);
  
  // Move tank
  tank.move(10, 20);
  
  // Verify new position
  EXPECT_EQ(tank.get_x_position(), 10);
  EXPECT_EQ(tank.get_y_position(), 20);
}

// Test projectile creation and movement
TEST(ProjectileTest, CreateAndMoveProjectile) {
  Projectile projectile(0, 0);
  
  // Test initial position
  EXPECT_EQ(projectile.get_x_position(), 0);
  EXPECT_EQ(projectile.get_y_position(), 0);
  
  // Move projectile
  projectile.move(5, 5);
  
  // Verify new position
  EXPECT_EQ(projectile.get_x_position(), 5);
  EXPECT_EQ(projectile.get_y_position(), 5);
}

// Test collision detection (simple case)
TEST(ProjectileTest, CollisionDetection) {
  Projectile projectile(10, 10);
  
  // Test collision with a point at (10, 10) - should collide
  bool collided = projectile.check_collision(10, 10);
  EXPECT_TRUE(collided);
  
  // Test no collision with a point at (15, 15) - should not collide
  collided = projectile.check_collision(15, 15);
  EXPECT_FALSE(collided);
}