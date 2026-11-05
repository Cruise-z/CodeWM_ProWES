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
/// @brief Automated test file for the Flappy Bird game.
/// This file contains protocol-level tests to verify basic runtime wiring
/// and one small core rule implementation.

#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/// @brief Test to verify basic runtime wiring
/// Ensures that the Game class can be instantiated and run without exceptions
TEST(GameTest, BasicRuntimeWiring) {
  // Create a game instance
  Game game;
  
  // Verify that the game can be constructed
  ASSERT_NO_THROW(Game());
  
  // Verify that run method doesn't throw
  ASSERT_NO_THROW(game.run());
}

/// @brief Test to verify core rule: Bird flap functionality
/// Tests that the Bird class can flap and change its state correctly
TEST(BirdTest, FlapFunctionality) {
  // Create a bird instance
  Bird bird;
  
  // Verify initial state
  EXPECT_EQ(bird.get_position(), 0);
  
  // Test flap functionality
  bird.flap();
  EXPECT_EQ(bird.get_position(), 1);
  
  // Test multiple flaps
  bird.flap();
  EXPECT_EQ(bird.get_position(), 2);
}

/// @brief Test to verify core rule: Pipe movement
/// Tests that the Pipe class can move and generate new pipes
TEST(PipeTest, MovementAndGeneration) {
  // Create a pipe instance
  Pipe pipe;
  
  // Verify initial state
  EXPECT_EQ(pipe.get_x_position(), 0);
  
  // Test movement
  pipe.move();
  EXPECT_EQ(pipe.get_x_position(), 1);
  
  // Test multiple movements
  pipe.move();
  EXPECT_EQ(pipe.get_x_position(), 2);
  
  // Test pipe generation (should reset position)
  pipe.generate();
  EXPECT_EQ(pipe.get_x_position(), 0);
}

/// @brief Test to verify core rule: Score update
/// Tests that the Score class can update and retrieve score correctly
TEST(ScoreTest, ScoreUpdate) {
  // Create a score instance
  Score score;
  
  // Verify initial score
  EXPECT_EQ(score.get_score(), 0);
  
  // Test score update
  score.update();
  EXPECT_EQ(score.get_score(), 1);
  
  // Test multiple updates
  score.update();
  EXPECT_EQ(score.get_score(), 2);
}