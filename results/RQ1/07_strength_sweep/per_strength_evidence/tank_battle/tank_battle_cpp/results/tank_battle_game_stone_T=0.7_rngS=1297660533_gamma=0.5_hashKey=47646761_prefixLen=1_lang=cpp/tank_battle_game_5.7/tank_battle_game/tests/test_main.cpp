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
  // The test merely verifies that the engine can be instantiated and run
  // without throwing exceptions. The actual game logic is tested separately.
  EXPECT_NO_THROW(game_engine.run());
}

// Test one small core rule - verify that score is updated when a projectile
// collides with a target
TEST(ScoreTest, UpdateScoreOnCollision) {
  Score score;
  const int initial_score = score.get_score();
  
  // Simulate a hit - this would normally happen in the game loop
  // when a projectile checks collision with a target
  score.update(100); // Add 100 points for destroying a target
  
  const int expected_score = initial_score + 100;
  EXPECT_EQ(score.get_score(), expected_score);
}

// Test tank movement behavior
TEST(TankTest, MoveTank) {
  Tank tank;
  const auto initial_position = tank.get_position();
  
  // Move the tank
  tank.move(10, 10);
  
  const auto new_position = tank.get_position();
  EXPECT_NE(initial_position.x, new_position.x);
  EXPECT_NE(initial_position.y, new_position.y);
}

// Test projectile movement and collision detection
TEST(ProjectileTest, MoveProjectileAndCheckCollision) {
  Projectile projectile(0, 0);
  const auto initial_position = projectile.get_position();
  
  // Move the projectile
  projectile.move();
  
  const auto new_position = projectile.get_position();
  EXPECT_NE(initial_position.x, new_position.x);
  EXPECT_NE(initial_position.y, new_position.y);
  
  // Test collision checking - no collision at initial position
  EXPECT_FALSE(projectile.check_collision(0, 0));
}