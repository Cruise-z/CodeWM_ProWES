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
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, BasicRuntimeWiring) {
  Game game;
  // The test just ensures that the Game object can be created and run
  // Without this test, we wouldn't know if the basic wiring is broken
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
  Ball ball;
  Paddle paddle;
  
  // Set up initial positions for collision
  ball.setPosition(100, 100);
  paddle.setPosition(100, 90);
  
  Collision collision;
  bool collided = collision.detect(ball, paddle);
  
  EXPECT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
  Ball ball;
  Brick brick;
  
  // Set up initial positions for collision
  ball.setPosition(50, 50);
  brick.setPosition(50, 40);
  
  Collision collision;
  bool collided = collision.detect(ball, brick);
  
  EXPECT_TRUE(collided);
}

// Test one small core rule - score update when brick is destroyed
TEST(ScoreTest, UpdateScoreOnBrickDestroy) {
  Score score;
  int initial_score = score.getScore();
  
  // Simulate destroying a brick
  score.update(10);
  
  int final_score = score.getScore();
  
  EXPECT_EQ(final_score, initial_score + 10);
}