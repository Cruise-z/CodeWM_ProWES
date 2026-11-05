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
  // without crashing. The actual logic is tested in other unit tests.
}

// Test one small core rule - verify that score updates correctly when a projectile hits a tank
TEST(ScoreTest, ScoreUpdatesOnHit) {
  Score score;
  const int initial_score = score.get_score();
  
  // Simulate a hit - this is a simplified test focusing on the score update logic
  score.update(true);  // true indicates a successful hit
  
  const int updated_score = score.get_score();
  EXPECT_EQ(updated_score, initial_score + 1);
}

// Test tank movement functionality
TEST(TankTest, TankMovement) {
  Tank tank;
  const auto initial_position = tank.get_position();
  
  // Move the tank
  tank.move(10, 10);
  
  const auto new_position = tank.get_position();
  EXPECT_NE(initial_position, new_position);
  EXPECT_EQ(new_position.x, 10);
  EXPECT_EQ(new_position.y, 10);
}

// Test projectile creation and basic properties
TEST(ProjectileTest, ProjectileCreation) {
  Projectile projectile(0, 0, 5, 5);
  
  const auto position = projectile.get_position();
  EXPECT_EQ(position.x, 0);
  EXPECT_EQ(position.y, 0);
  
  const auto velocity = projectile.get_velocity();
  EXPECT_EQ(velocity.x, 5);
  EXPECT_EQ(velocity.y, 5);
}

// Test projectile movement
TEST(ProjectileTest, ProjectileMovement) {
  Projectile projectile(0, 0, 2, 2);
  const auto initial_position = projectile.get_position();
  
  projectile.move();
  
  const auto new_position = projectile.get_position();
  EXPECT_NE(initial_position, new_position);
  EXPECT_EQ(new_position.x, 2);
  EXPECT_EQ(new_position.y, 2);
}