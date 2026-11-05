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
  // Just verify we can create the object and call run without throwing
  // Since run() is a void function, we just ensure no exceptions are thrown
  EXPECT_NO_THROW(game.run());
}

/// @brief Test Bird movement logic.
TEST(BirdTest, MovementLogic) {
  Bird bird;
  
  // Test initial position
  EXPECT_EQ(bird.getPosition(), 0);
  
  // Test flap action
  bird.flap();
  // After flap, position should increase (simplified assumption)
  EXPECT_GT(bird.getPosition(), 0);
  
  // Test fall action
  bird.fall();
  // After fall, position should decrease
  EXPECT_LT(bird.getPosition(), 1);  // Assuming flap moved it up by 1
}

/// @brief Test Pipe generation and movement.
TEST(PipeTest, GenerationAndMovement) {
  Pipe pipe;
  
  // Test initial state
  EXPECT_FALSE(pipe.isPassed());
  
  // Test movement
  pipe.move();
  // Move should update internal state, but we don't have specific assertions
  // without more detailed interface
}

/// @brief Test Score update functionality.
TEST(ScoreTest, UpdateFunctionality) {
  Score score;
  
  // Test initial score
  EXPECT_EQ(score.getValue(), 0);
  
  // Test update
  score.update();
  // Score should increment by 1
  EXPECT_EQ(score.getValue(), 1);
}