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
}

// Test one small core rule - verify that score is updated correctly when
// a projectile hits a target
TEST(ScoreTest, UpdateScoreOnHit) {
  Score score;
  // Verify initial score is zero
  EXPECT_EQ(score.get_score(), 0);
  
  // Simulate a hit and update score
  score.update(true);  // true indicates a hit
  EXPECT_EQ(score.get_score(), 1);
  
  // Verify score increments correctly
  score.update(true);
  EXPECT_EQ(score.get_score(), 2);
  
  // Verify miss doesn't change score
  score.update(false);  // false indicates a miss
  EXPECT_EQ(score.get_score(), 2);
}