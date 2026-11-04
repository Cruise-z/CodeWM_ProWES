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
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensuring the Game can be instantiated and run
TEST(GameTest, CanBeInstantiatedAndRun) {
  Game game;
  // This test ensures the basic wiring works and no crashes occur during
  // instantiation and initial run call
  EXPECT_NO_THROW(game.run());
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
  Bird bird;
  const float initial_position = bird.getPosition();
  bird.flap();
  const float new_position = bird.getPosition();
  
  // After flapping, position should increase (assuming positive Y direction means up)
  EXPECT_GT(new_position, initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MovementReducesXPosition) {
  Pipe pipe;
  const float initial_x = pipe.getX();
  pipe.move();
  const float new_x = pipe.getX();
  
  // After moving, X position should decrease (assuming left-to-right movement)
  EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score update increases score
TEST(ScoreTest, UpdateIncreasesScore) {
  Score score;
  const int initial_score = score.getScore();
  score.update();
  const int new_score = score.getScore();
  
  // After updating, score should increase
  EXPECT_GT(new_score, initial_score);
}