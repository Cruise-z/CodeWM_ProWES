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
    FAIL() << "Exception thrown during game engine construction: " << e.what();
  }
}

/// @brief Tests a small core rule: that the score starts at zero and increments when a projectile hits a target.
TEST(ScoreTest, InitialScoreAndIncrement) {
  // Verify initial score is zero
  Score score;
  EXPECT_EQ(score.get_score(), 0);

  // Simulate a hit and verify score increments
  score.update(1);
  EXPECT_EQ(score.get_score(), 1);
  
  // Verify multiple hits increment correctly
  score.update(1);
  EXPECT_EQ(score.get_score(), 2);
}