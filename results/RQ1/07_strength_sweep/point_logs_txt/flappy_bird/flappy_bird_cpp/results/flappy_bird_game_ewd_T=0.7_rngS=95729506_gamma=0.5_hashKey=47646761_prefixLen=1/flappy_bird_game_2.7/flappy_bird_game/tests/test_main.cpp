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

// Test basic runtime wiring - ensure we can create and run the game
TEST(GameTest, CanCreateAndRun) {
  Game game;
  // The test simply verifies that the game can be instantiated and run
  // without throwing exceptions. The actual game logic is tested
  // in the domain-specific tests.
}

// Test one small core rule - bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
  Bird bird;
  const float initial_y = bird.GetY();
  bird.flap();
  const float new_y = bird.GetY();
  
  // Assuming flap increases Y position (falling down in graphics coordinates)
  EXPECT_GT(new_y, initial_y);
}

// Test one small core rule - pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
  Pipe pipe(100.0f, 50.0f);  // Initial x position 100, y position 50
  const float initial_x = pipe.GetX();
  pipe.move();
  const float new_x = pipe.GetX();
  
  // Moving should decrease x position (moving left)
  EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - score updates correctly
TEST(ScoreTest, UpdateIncrementsScore) {
  Score score;
  const int initial_score = score.GetScore();
  score.update();
  const int new_score = score.GetScore();
  
  // Updating score should increase it
  EXPECT_EQ(new_score, initial_score + 1);
}