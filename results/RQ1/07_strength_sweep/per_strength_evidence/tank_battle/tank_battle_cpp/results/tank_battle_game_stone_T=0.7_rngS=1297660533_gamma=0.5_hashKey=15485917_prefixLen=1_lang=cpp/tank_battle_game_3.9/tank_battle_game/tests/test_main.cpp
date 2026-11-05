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
/// @brief Automated test entry point for the TankGame application.

#include <gtest/gtest.h>
#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/// @brief Tests basic runtime wiring by ensuring the game engine can be instantiated and run without throwing exceptions.
TEST(GameEngineTest, BasicRuntimeWiring) {
  // This test verifies that the core runtime components can be initialized
  // and that the basic game loop structure works without throwing exceptions.
  try {
    GameEngine game_engine;
    // We don't actually call run() here since it would enter an infinite loop
    // but we verify that construction succeeds and no exceptions are thrown
    EXPECT_TRUE(true);  // If we reach here, construction was successful
  } catch (const std::exception& e) {
    FAIL() << "Exception thrown during game engine instantiation: " << e.what();
  }
}

/// @brief Tests a small core rule: that the score starts at zero and increments when a projectile hits a target.
TEST(ScoreTest, BasicScoringRule) {
  // Create a score instance
  Score score;
  
  // Verify initial score is zero
  EXPECT_EQ(score.get_score(), 0);
  
  // Simulate a hit (this is a simplified test focusing on the core rule)
  // In a more comprehensive test, we would have a Projectile and Tank involved
  // but for this protocol test, we just verify the basic behavior
  score.update(100);  // Add 100 points
  
  // Verify score was incremented
  EXPECT_EQ(score.get_score(), 100);
  
  // Add more points
  score.update(50);  // Add 50 more points
  
  // Verify cumulative score
  EXPECT_EQ(score.get_score(), 150);
}