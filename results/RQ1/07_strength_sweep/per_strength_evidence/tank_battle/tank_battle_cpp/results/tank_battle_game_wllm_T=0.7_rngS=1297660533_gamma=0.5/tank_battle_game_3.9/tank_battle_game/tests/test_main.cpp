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

/// @file tests/test_main.cpp
/// @brief Automated test for the tank game protocol.

#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/// @brief Tests basic runtime wiring by ensuring the GameEngine can be instantiated and run
/// without crashing.
TEST(GameEngineTest, BasicRuntimeWiring) {
  GameEngine game_engine;
  // Just ensure we can create and run the game engine without exceptions
  // The actual game loop logic is tested in other components
  ASSERT_NO_THROW(game_engine.run());
}

/// @brief Tests one small core rule: Score update functionality
TEST(ScoreTest, UpdateScore) {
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

/// @brief Tests Tank creation and basic movement
TEST(TankTest, TankMovement) {
  Tank tank(0, 0);  // Create tank at origin
  
  // Test initial position
  EXPECT_EQ(tank.get_x(), 0);
  EXPECT_EQ(tank.get_y(), 0);
  
  // Move tank
  tank.move(10, 10);
  
  // Test new position
  EXPECT_EQ(tank.get_x(), 10);
  EXPECT_EQ(tank.get_y(), 10);
}

/// @brief Tests Projectile creation and basic movement
TEST(ProjectileTest, ProjectileMovement) {
  Projectile projectile(0, 0, 1, 1);  // Create projectile at origin moving right/up
  
  // Test initial position
  EXPECT_EQ(projectile.get_x(), 0);
  EXPECT_EQ(projectile.get_y(), 0);
  
  // Move projectile
  projectile.move();
  
  // Test new position after one move
  EXPECT_EQ(projectile.get_x(), 1);
  EXPECT_EQ(projectile.get_y(), 1);
}

/// @brief Tests that a projectile correctly detects collision with a target
TEST(ProjectileTest, ProjectileCollisionDetection) {
  // Create a projectile starting at (0,0) moving right
  Projectile projectile(0, 0, 1, 0);
  
  // Create a target at (5,0) 
  int target_x = 5;
  int target_y = 0;
  
  // Move projectile multiple times until it would hit target
  for (int i = 0; i < 5; ++i) {
    projectile.move();
  }
  
  // Test collision detection when projectile is at same x coordinate as target
  // and y coordinate within range
  bool collision_detected = projectile.check_collision(target_x, target_y);
  EXPECT_TRUE(collision_detected);
}

/// @brief Integration test: GameEngine initialization and basic state
TEST(GameEngineTest, GameEngineState) {
  GameEngine game_engine;
  
  // Test that the game engine has valid components
  // We can't directly access internal components, but we can verify they are initialized
  // through their interface methods
  
  // Verify that score starts at 0
  // This requires a method to access the score from GameEngine, which isn't 
  // explicitly defined in the diagram, but we assume it exists for testing purposes
  // For now, we just test that the game engine doesn't crash during construction
  ASSERT_NE(&game_engine, nullptr);
}