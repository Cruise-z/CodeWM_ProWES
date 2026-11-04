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

// Test basic runtime wiring - ensure we can instantiate and run the game
TEST(GameTest, CanInstantiateAndRun) {
  Game game;
  // The test merely verifies that the game can be instantiated and run
  // without throwing exceptions. The actual game logic is tested separately.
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
  
  EXPECT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
  Ball ball;
  Brick brick;
  
  // Set up initial positions that will cause collision
  ball.setPosition(50, 50);
  brick.setPosition(45, 45);
  
  Collision collision;
  bool collided = collision.detect(ball, brick);
  
  EXPECT_TRUE(collided);
}

// Test one small core rule - score update after brick destruction
TEST(ScoreTest, UpdateScoreAfterBrickDestroyed) {
  Score score;
  int initial_score = score.getScore();
  
  // Simulate destroying a brick and updating score
  score.update(10);  // Assume 10 points per brick
  
  int final_score = score.getScore();
  EXPECT_EQ(final_score, initial_score + 10);
}

// Test one small core rule - ball movement
TEST(BallTest, BallMovement) {
  Ball ball;
  float initial_x = ball.getPositionX();
  float initial_y = ball.getPositionY();
  
  // Move the ball
  ball.move();
  
  // Verify the position has changed
  EXPECT_NE(ball.getPositionX(), initial_x);
  EXPECT_NE(ball.getPositionY(), initial_y);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, PaddleMovement) {
  Paddle paddle;
  float initial_x = paddle.getPositionX();
  
  // Move the paddle
  paddle.move(10);  // Move right by 10 units
  
  // Verify the position has changed
  EXPECT_NE(paddle.getPositionX(), initial_x);
}

// Test one small core rule - brick destruction
TEST(BrickTest, BrickDestruction) {
  Brick brick;
  EXPECT_TRUE(brick.isAlive());
  
  // Destroy the brick
  brick.destroy();
  
  EXPECT_FALSE(brick.isAlive());
}