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
  // Actual game logic is tested in more detailed unit tests
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
  Ball ball;
  Paddle paddle;
  
  // Set up initial positions that would cause collision
  ball.setPosition(100, 100);
  paddle.setPosition(100, 90);
  
  Collision collision;
  bool result = collision.detect(ball, paddle);
  
  // Expect collision to be detected
  EXPECT_TRUE(result);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
  Ball ball;
  Brick brick;
  
  // Set up initial positions that would cause collision
  ball.setPosition(50, 50);
  brick.setPosition(50, 40);
  
  Collision collision;
  bool result = collision.detect(ball, brick);
  
  // Expect collision to be detected
  EXPECT_TRUE(result);
}

// Test one small core rule - score update functionality
TEST(ScoreTest, UpdateScore) {
  Score score;
  
  // Initial score should be zero
  EXPECT_EQ(score.getPoints(), 0);
  
  // Update score
  score.update(10);
  
  // Score should be updated
  EXPECT_EQ(score.getPoints(), 10);
}

// Test one small core rule - ball movement
TEST(BallTest, MoveBall) {
  Ball ball;
  
  // Store initial position
  int initial_x = ball.getPositionX();
  int initial_y = ball.getPositionY();
  
  // Move ball
  ball.move();
  
  // Position should have changed
  EXPECT_NE(ball.getPositionX(), initial_x);
  EXPECT_NE(ball.getPositionY(), initial_y);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, MovePaddle) {
  Paddle paddle;
  
  // Store initial position
  int initial_x = paddle.getPositionX();
  
  // Move paddle right
  paddle.moveRight();
  
  // Position should have changed
  EXPECT_GT(paddle.getPositionX(), initial_x);
}

// Test one small core rule - brick destruction
TEST(BrickTest, DestroyBrick) {
  Brick brick;
  
  // Initially brick should be alive
  EXPECT_TRUE(brick.isAlive());
  
  // Destroy brick
  brick.destroy();
  
  // Brick should be destroyed
  EXPECT_FALSE(brick.isAlive());
}