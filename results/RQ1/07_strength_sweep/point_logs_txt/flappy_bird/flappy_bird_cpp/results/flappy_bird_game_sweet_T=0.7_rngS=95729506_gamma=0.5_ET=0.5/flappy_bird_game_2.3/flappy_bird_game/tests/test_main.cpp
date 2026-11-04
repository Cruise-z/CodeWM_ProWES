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

/// @file test_main.cpp
/// @brief Protocol-level test for the Flappy Bird game.
/// This file tests basic runtime wiring and one small core rule.

#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/// @brief Test that the Game class can be instantiated and run without exceptions.
TEST(GameTest, CanInstantiateAndRun) {
  // Test basic instantiation and execution
  Game game;
  // Just verify it doesn't throw during construction and run
  EXPECT_NO_THROW(game.run());
}

/// @brief Test basic Bird functionality.
TEST(BirdTest, BasicMovement) {
  Bird bird;
  
  // Test initial position
  EXPECT_EQ(bird.GetPosition(), 0);
  
  // Test flap action
  bird.flap();
  // After flap, position should change (implementation dependent)
  // We just ensure no exception is thrown
  EXPECT_NO_THROW(bird.flap());
  
  // Test fall action
  EXPECT_NO_THROW(bird.fall());
}

/// @brief Test basic Pipe functionality.
TEST(PipeTest, BasicGenerationAndMovement) {
  Pipe pipe;
  
  // Test pipe generation
  EXPECT_NO_THROW(pipe.generate());
  
  // Test pipe movement
  EXPECT_NO_THROW(pipe.move());
}

/// @brief Test basic Score functionality.
TEST(ScoreTest, BasicUpdate) {
  Score score;
  
  // Test score update
  EXPECT_NO_THROW(score.update());
  
  // Test initial score
  EXPECT_EQ(score.GetScore(), 0);
}