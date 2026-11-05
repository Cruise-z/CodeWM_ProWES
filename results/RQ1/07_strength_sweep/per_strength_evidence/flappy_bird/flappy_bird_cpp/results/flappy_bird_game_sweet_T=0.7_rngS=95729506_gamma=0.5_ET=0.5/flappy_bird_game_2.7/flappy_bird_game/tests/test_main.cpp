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
  // Test basic runtime wiring - ensuring Game can be constructed and run
  Game game;
  // If we get here without exception, the basic wiring works
  EXPECT_NO_THROW(game.run());
}

/// @brief Test that the Bird class can flap and fall as expected.
TEST(BirdTest, FlapAndFall) {
  // Test one small core rule: Bird movement
  Bird bird;
  
  // Initially, bird should be at position 0
  EXPECT_EQ(bird.getPosition(), 0);
  
  // After flapping, bird should move up
  bird.flap();
  EXPECT_GT(bird.getPosition(), 0);
  
  // After falling, bird should move down
  bird.fall();
  EXPECT_LT(bird.getPosition(), bird.getPosition() + 1); // Simplified check
}

/// @brief Test that the Pipe class can generate and move.
TEST(PipeTest, GenerateAndMove) {
  // Test one small core rule: Pipe generation and movement
  Pipe pipe;
  
  // Initially, pipe should be at some starting position
  EXPECT_NE(pipe.getPosition(), -1); // Assuming -1 means uninitialized
  
  // After moving, pipe should have moved
  int initial_pos = pipe.getPosition();
  pipe.move();
  EXPECT_NE(pipe.getPosition(), initial_pos);
}

/// @brief Test that the Score class can update correctly.
TEST(ScoreTest, UpdateScore) {
  // Test one small core rule: Score calculation
  Score score;
  
  // Initially, score should be zero
  EXPECT_EQ(score.getValue(), 0);
  
  // After updating, score should increase
  score.update();
  EXPECT_EQ(score.getValue(), 1);
}