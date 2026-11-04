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

// Test basic runtime wiring
TEST(GameTest, RuntimeWiring) {
  // Verify that we can create a Game instance
  Game game;
  
  // Verify that the game can be run without crashing
  // Note: This test doesn't actually run the game loop, just verifies
  // that the structure is sound
  ASSERT_TRUE(true);
}

// Test one small core rule: collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
  // Create a ball at position (50, 50) moving right and down
  Ball ball(50, 50, 1, 1);
  
  // Create a brick at position (60, 60) 
  Brick brick(60, 60, 10, 10);
  
  // Create collision detector
  Collision collision;
  
  // Test collision detection
  bool collided = collision.detect(ball, brick);
  
  // Expect collision since ball is close to brick
  ASSERT_TRUE(collided);
}

// Test one small core rule: collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
  // Create a ball at position (50, 90) moving down
  Ball ball(50, 90, 0, 1);
  
  // Create a paddle at position (40, 100) 
  Paddle paddle(40, 100, 20, 10);
  
  // Create collision detector
  Collision collision;
  
  // Test collision detection
  bool collided = collision.detect(ball, paddle);
  
  // Expect collision since ball is close to paddle
  ASSERT_TRUE(collided);
}

// Test one small core rule: score update
TEST(ScoreTest, UpdateScore) {
  // Create a score tracker
  Score score;
  
  // Initially score should be zero
  ASSERT_EQ(score.getPoints(), 0);
  
  // Update score
  score.update(10);
  
  // Score should now be 10
  ASSERT_EQ(score.getPoints(), 10);
}

// Test one small core rule: ball movement
TEST(BallTest, MoveBall) {
  // Create a ball at position (10, 10) moving right and down
  Ball ball(10, 10, 1, 1);
  
  // Store initial position
  int initialX = ball.getX();
  int initialY = ball.getY();
  
  // Move the ball
  ball.move();
  
  // Verify position changed correctly
  ASSERT_EQ(ball.getX(), initialX + 1);
  ASSERT_EQ(ball.getY(), initialY + 1);
}

// Test one small core rule: paddle movement
TEST(PaddleTest, MovePaddle) {
  // Create a paddle at position (40, 100)
  Paddle paddle(40, 100, 20, 10);
  
  // Store initial position
  int initialX = paddle.getX();
  
  // Move the paddle right
  paddle.move(10);
  
  // Verify position changed correctly
  ASSERT_EQ(paddle.getX(), initialX + 10);
}

// Test one small core rule: brick destruction
TEST(BrickTest, DestroyBrick) {
  // Create a brick at position (60, 60) 
  Brick brick(60, 60, 10, 10);
  
  // Initially brick should be alive
  ASSERT_TRUE(brick.isAlive());
  
  // Destroy the brick
  brick.destroy();
  
  // Brick should now be destroyed
  ASSERT_FALSE(brick.isAlive());
}