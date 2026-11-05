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
  // Just test that the game can be constructed and run without throwing exceptions
  // The actual game loop logic is tested through other components
  ASSERT_NO_THROW(game.run());
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
  Ball ball;
  Brick brick;
  
  // Set up initial positions for collision test
  ball.setPosition(100, 100);
  brick.setPosition(105, 105);
  
  // Test collision detection
  Collision collision;
  bool collided = collision.detect(ball, brick);
  
  // Expect collision when ball is close enough to brick
  ASSERT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
  Ball ball;
  Paddle paddle;
  
  // Set up initial positions for collision test
  ball.setPosition(100, 50);
  paddle.setPosition(95, 55);
  
  // Test collision detection
  Collision collision;
  bool collided = collision.detect(ball, paddle);
  
  // Expect collision when ball is close enough to paddle
  ASSERT_TRUE(collided);
}

// Test one small core rule - score update functionality
TEST(ScoreTest, UpdateScore) {
  Score score;
  
  // Initial score should be zero
  ASSERT_EQ(score.getPoints(), 0);
  
  // Update score
  score.update(10);
  
  // Score should be updated
  ASSERT_EQ(score.getPoints(), 10);
}

// Test one small core rule - ball movement
TEST(BallTest, MoveBall) {
  Ball ball;
  
  // Get initial position
  int initial_x = ball.getX();
  int initial_y = ball.getY();
  
  // Move the ball
  ball.move();
  
  // Position should have changed
  ASSERT_NE(ball.getX(), initial_x);
  ASSERT_NE(ball.getY(), initial_y);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, MovePaddle) {
  Paddle paddle;
  
  // Get initial position
  int initial_x = paddle.getX();
  
  // Move the paddle
  paddle.move(10); // Move right by 10 units
  
  // Position should have changed
  ASSERT_GT(paddle.getX(), initial_x);
}

// Test one small core rule - brick destruction
TEST(BrickTest, DestroyBrick) {
  Brick brick;
  
  // Brick should initially be alive
  ASSERT_TRUE(brick.isAlive());
  
  // Destroy the brick
  brick.destroy();
  
  // Brick should now be destroyed
  ASSERT_FALSE(brick.isAlive());
}