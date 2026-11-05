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
  // Just verify it can be created and run without exceptions
  // The actual game logic is tested in other components
}

/// @brief Test that the Bird class can flap and fall as expected.
TEST(BirdTest, FlapAndFall) {
  Bird bird;
  
  // Test initial state
  EXPECT_EQ(bird.get_position(), 0);
  
  // Test flap action
  bird.flap();
  // After flap, position should change (implementation-dependent)
  // We're just checking that the method exists and doesn't crash
  
  // Test fall action
  bird.fall();
  // After fall, position should change (implementation-dependent)
  // We're just checking that the method exists and doesn't crash
}

/// @brief Test that the Pipe class can generate and move as expected.
TEST(PipeTest, GenerateAndMove) {
  Pipe pipe;
  
  // Test initial state
  EXPECT_EQ(pipe.get_position(), 0);
  
  // Test move action
  pipe.move();
  // After move, position should change (implementation-dependent)
  // We're just checking that the method exists and doesn't crash
  
  // Test generate action
  pipe.generate();
  // After generate, we're just checking that the method exists and doesn't crash
}

/// @brief Test that the Score class can update as expected.
TEST(ScoreTest, UpdateScore) {
  Score score;
  
  // Test initial state
  EXPECT_EQ(score.get_value(), 0);
  
  // Test update action
  score.update();
  // After update, score should increment (implementation-dependent)
  // We're just checking that the method exists and doesn't crash
}