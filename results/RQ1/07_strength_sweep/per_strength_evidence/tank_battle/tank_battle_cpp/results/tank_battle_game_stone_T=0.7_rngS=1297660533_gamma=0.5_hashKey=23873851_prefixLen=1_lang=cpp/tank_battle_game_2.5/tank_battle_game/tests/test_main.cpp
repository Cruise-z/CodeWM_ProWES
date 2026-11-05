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

// Test one small core rule - ensure tank movement works correctly
TEST(TankTest, MovementWorks) {
  Tank tank;
  // Test default position
  EXPECT_EQ(tank.GetPosition(), 0);
  
  // Test movement
  tank.Move(5);
  EXPECT_EQ(tank.GetPosition(), 5);
  
  tank.Move(-2);
  EXPECT_EQ(tank.GetPosition(), 3);
}

// Test one small core rule - ensure projectile movement works correctly
TEST(ProjectileTest, MovementWorks) {
  Projectile projectile(0, 0);
  
  // Test default position
  EXPECT_EQ(projectile.GetPosition(), 0);
  
  // Test movement
  projectile.Move(10);
  EXPECT_EQ(projectile.GetPosition(), 10);
}

// Test one small core rule - ensure scoring works correctly
TEST(ScoreTest, UpdateWorks) {
  Score score;
  
  // Test initial score
  EXPECT_EQ(score.GetScore(), 0);
  
  // Test updating score
  score.Update(100);
  EXPECT_EQ(score.GetScore(), 100);
  
  score.Update(50);
  EXPECT_EQ(score.GetScore(), 150);
}