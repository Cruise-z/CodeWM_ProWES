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

// Test one small core rule - verify that the scoring system works correctly
TEST(ScoreTest, UpdateScoreWorks) {
  Score score;
  // Initially, score should be zero
  EXPECT_EQ(score.get_score(), 0);
  
  // Update score by 10 points
  score.update(10);
  EXPECT_EQ(score.get_score(), 10);
  
  // Update score by another 5 points
  score.update(5);
  EXPECT_EQ(score.get_score(), 15);
}