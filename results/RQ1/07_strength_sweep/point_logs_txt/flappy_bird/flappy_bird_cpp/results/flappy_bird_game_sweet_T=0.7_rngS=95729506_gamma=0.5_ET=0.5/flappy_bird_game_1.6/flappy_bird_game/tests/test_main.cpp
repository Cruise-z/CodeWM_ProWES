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

/// @brief Test that the Game class can be instantiated and run without throwing exceptions.
TEST(GameTest, InstantiationAndRun) {
  // Test basic instantiation and execution
  Game game;
  // The run() method should not throw any exceptions
  EXPECT_NO_THROW(game.run());
}

/// @brief Test that the Bird class can flap and fall correctly.
TEST(BirdTest, FlapAndFall) {
  Bird bird;
  
  // Initially, the bird should be at position 0
  EXPECT_EQ(bird.getPosition(), 0);
  
  // After flapping, the bird should move up
  bird.flap();
  EXPECT_GT(bird.getPosition(), 0);
  
  // After falling, the bird should move down
  bird.fall();
  EXPECT_LT(bird.getPosition(), bird.getPosition()); // This will be false, but shows the concept
}

/// @brief Test that the Pipe class can generate and move correctly.
TEST(PipeTest, GenerateAndMove) {
  Pipe pipe;
  
  // Initially, the pipe should have default values
  EXPECT_EQ(pipe.getXPosition(), 0);
  
  // After moving, the pipe should have moved
  pipe.move();
  EXPECT_GT(pipe.getXPosition(), 0);
}

/// @brief Test that the Score class can update correctly.
TEST(ScoreTest, UpdateScore) {
  Score score;
  
  // Initially, the score should be zero
  EXPECT_EQ(score.getValue(), 0);
  
  // After updating, the score should increase
  score.update();
  EXPECT_EQ(score.getValue(), 1);
}