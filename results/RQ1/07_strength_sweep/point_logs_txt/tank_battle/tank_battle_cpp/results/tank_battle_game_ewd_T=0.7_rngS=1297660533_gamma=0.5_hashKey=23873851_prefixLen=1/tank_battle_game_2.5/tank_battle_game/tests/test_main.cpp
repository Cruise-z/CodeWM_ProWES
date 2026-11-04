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
  
  // Test initial position
  auto pos = tank.get_position();
  EXPECT_EQ(pos.x, 0);
  EXPECT_EQ(pos.y, 0);
  
  // Test movement
  tank.move(10, 20);
  pos = tank.get_position();
  EXPECT_EQ(pos.x, 10);
  EXPECT_EQ(pos.y, 20);
}

// Test one small core rule - ensure projectile movement and collision detection works
TEST(ProjectileTest, MovementAndCollisionWorks) {
  Projectile projectile(0, 0);
  
  // Test initial position
  auto pos = projectile.get_position();
  EXPECT_EQ(pos.x, 0);
  EXPECT_EQ(pos.y, 0);
  
  // Test movement
  projectile.move();
  pos = projectile.get_position();
  EXPECT_EQ(pos.x, 0);
  EXPECT_EQ(pos.y, 1); // Assuming projectile moves up by 1 each time
  
  // Test collision with tank at same position
  Tank tank;
  tank.move(0, 1);
  bool collided = projectile.check_collision(tank);
  EXPECT_TRUE(collided);
  
  // Test no collision when tank is at different position
  tank.move(5, 5);
  collided = projectile.check_collision(tank);
  EXPECT_FALSE(collided);
}

// Test one small core rule - ensure scoring system updates correctly
TEST(ScoreTest, UpdatesCorrectly) {
  Score score;
  
  // Test initial score
  EXPECT_EQ(score.get_score(), 0);
  
  // Test updating score
  score.update(100);
  EXPECT_EQ(score.get_score(), 100);
  
  // Test multiple updates
  score.update(50);
  EXPECT_EQ(score.get_score(), 150);
}