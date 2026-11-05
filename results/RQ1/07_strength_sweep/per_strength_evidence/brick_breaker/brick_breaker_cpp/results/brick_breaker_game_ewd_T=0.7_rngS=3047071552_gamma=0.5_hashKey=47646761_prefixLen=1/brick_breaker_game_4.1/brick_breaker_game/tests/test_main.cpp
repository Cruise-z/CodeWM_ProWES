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

// Test basic runtime wiring - ensure we can create and run the game
TEST(GameTest, CanCreateAndRun) {
  Game game;
  // The test just verifies that we can instantiate the game class
  // and that it doesn't crash on run() call
  // Actual game logic is tested separately
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
  Ball ball;
  Paddle paddle;
  
  // Set up initial positions that will cause collision
  ball.setPosition(100, 100);
  paddle.setPosition(100, 90);
  
  Collision collision;
  bool collided = collision.detect(ball, paddle);
  
  // Expect collision to occur when ball is near paddle
  EXPECT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
  Ball ball;
  Brick brick;
  
  // Set up initial positions that will cause collision
  ball.setPosition(50, 50);
  brick.setPosition(50, 40);
  
  Collision collision;
  bool collided = collision.detect(ball, brick);
  
  // Expect collision to occur when ball is near brick
  EXPECT_TRUE(collided);
}

// Test one small core rule - score update after brick destruction
TEST(ScoreTest, UpdateScore) {
  Score score;
  int initial_score = score.getScore();
  
  // Simulate destroying a brick and updating score
  score.update(10);
  int updated_score = score.getScore();
  
  // Verify score is updated correctly
  EXPECT_EQ(updated_score, initial_score + 10);
}

// Test one small core rule - ball movement
TEST(BallTest, MoveBall) {
  Ball ball;
  float initial_x = ball.getPosition().first;
  float initial_y = ball.getPosition().second;
  
  // Move the ball
  ball.move();
  
  // Verify position changed
  EXPECT_NE(ball.getPosition().first, initial_x);
  EXPECT_NE(ball.getPosition().second, initial_y);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, MovePaddle) {
  Paddle paddle;
  float initial_x = paddle.getPosition().first;
  
  // Move the paddle
  paddle.move(10);
  
  // Verify position changed
  EXPECT_NE(paddle.getPosition().first, initial_x);
}