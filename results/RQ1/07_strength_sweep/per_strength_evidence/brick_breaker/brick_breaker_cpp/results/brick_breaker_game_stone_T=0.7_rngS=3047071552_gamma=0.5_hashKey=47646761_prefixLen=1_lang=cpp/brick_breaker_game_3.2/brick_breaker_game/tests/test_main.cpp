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
  // The test just verifies that we can instantiate the game
  // and that the run method doesn't crash
  EXPECT_NO_THROW(game.run());
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallCollidesWithPaddle) {
  Ball ball;
  Paddle paddle;
  Collision collision;
  
  // Set up initial positions that would cause a collision
  ball.setPosition(100, 100);
  paddle.setPosition(100, 90);
  
  // Verify collision is detected
  bool collided = collision.detect(ball, paddle);
  EXPECT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallCollidesWithBrick) {
  Ball ball;
  Brick brick;
  Collision collision;
  
  // Set up initial positions that would cause a collision
  ball.setPosition(50, 50);
  brick.setPosition(50, 40);
  
  // Verify collision is detected
  bool collided = collision.detect(ball, brick);
  EXPECT_TRUE(collided);
}

// Test one small core rule - score update after brick destruction
TEST(ScoreTest, UpdateScoreAfterBrickDestroyed) {
  Score score;
  Brick brick;
  
  // Initially score should be zero
  EXPECT_EQ(score.getScore(), 0);
  
  // Destroy a brick and update score
  brick.destroy();
  score.update(brick);
  
  // Score should increase by 10 points
  EXPECT_EQ(score.getScore(), 10);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, PaddleMovesLeft) {
  Paddle paddle;
  int initial_x = paddle.getPosition().first;
  
  // Move paddle left
  paddle.moveLeft();
  
  // Position should decrease
  EXPECT_LT(paddle.getPosition().first, initial_x);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, PaddleMovesRight) {
  Paddle paddle;
  int initial_x = paddle.getPosition().first;
  
  // Move paddle right
  paddle.moveRight();
  
  // Position should increase
  EXPECT_GT(paddle.getPosition().first, initial_x);
}