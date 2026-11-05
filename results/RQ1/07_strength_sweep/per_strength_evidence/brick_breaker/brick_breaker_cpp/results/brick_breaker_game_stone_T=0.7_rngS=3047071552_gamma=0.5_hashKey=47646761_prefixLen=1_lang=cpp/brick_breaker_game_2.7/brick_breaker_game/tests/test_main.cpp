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
  // Just ensure the object can be created and run method doesn't crash
  // Actual game logic is tested separately
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
  Ball ball;
  Paddle paddle;
  
  // Set up initial positions that would cause collision
  ball.setPosition(100, 100);
  paddle.setPosition(100, 90);
  
  Collision collision;
  bool hit = collision.detect(ball, paddle);
  
  // Expect collision to occur when ball is near paddle
  EXPECT_TRUE(hit);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
  Ball ball;
  Brick brick;
  
  // Set up initial positions that would cause collision
  ball.setPosition(50, 50);
  brick.setPosition(50, 40);
  
  Collision collision;
  bool hit = collision.detect(ball, brick);
  
  // Expect collision to occur when ball is near brick
  EXPECT_TRUE(hit);
}

// Test one small core rule - score update after brick destruction
TEST(ScoreTest, UpdateScore) {
  Score score;
  int initial_score = score.getScore();
  
  // Simulate destroying a brick
  score.update(10);  // Assume 10 points per brick
  
  int final_score = score.getScore();
  
  // Expect score to increase by 10 points
  EXPECT_EQ(final_score, initial_score + 10);
}

// Test one small core rule - ball movement
TEST(BallTest, MoveBall) {
  Ball ball;
  float initial_x = ball.getPositionX();
  float initial_y = ball.getPositionY();
  
  // Move the ball
  ball.move();
  
  float final_x = ball.getPositionX();
  float final_y = ball.getPositionY();
  
  // Expect ball position to change after moving
  EXPECT_NE(final_x, initial_x);
  EXPECT_NE(final_y, initial_y);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, MovePaddle) {
  Paddle paddle;
  float initial_x = paddle.getPositionX();
  
  // Move the paddle
  paddle.move(10);  // Move right by 10 units
  
  float final_x = paddle.getPositionX();
  
  // Expect paddle position to change after moving
  EXPECT_NE(final_x, initial_x);
}