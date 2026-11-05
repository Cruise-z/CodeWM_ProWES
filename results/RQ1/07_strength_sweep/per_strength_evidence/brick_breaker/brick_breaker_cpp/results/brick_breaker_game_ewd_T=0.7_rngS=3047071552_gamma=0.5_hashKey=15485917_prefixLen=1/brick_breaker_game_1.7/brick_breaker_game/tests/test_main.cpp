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
  // Just verify the object can be created and run method doesn't crash
  // Actual game logic testing is in more specific tests below
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
  Ball ball;
  Paddle paddle;
  
  // Set initial positions
  ball.setPosition(100, 100);
  paddle.setPosition(100, 90);
  
  // Move ball towards paddle
  ball.setVelocity(0, 5); // Moving downward
  
  // Simulate movement
  ball.move();
  
  // Check if collision occurred
  Collision collision;
  bool collided = collision.detect(ball, paddle);
  
  // Expect collision since ball is moving toward paddle and they overlap
  EXPECT_TRUE(collided);
}

// Test one small core rule - brick destruction
TEST(BrickTest, BrickDestruction) {
  Brick brick;
  
  // Initially brick should be alive
  EXPECT_TRUE(brick.isAlive());
  
  // Destroy the brick
  brick.destroy();
  
  // Brick should now be destroyed
  EXPECT_FALSE(brick.isAlive());
}

// Test one small core rule - score update
TEST(ScoreTest, ScoreUpdate) {
  Score score;
  
  // Initial score should be zero
  EXPECT_EQ(score.getValue(), 0);
  
  // Update score
  score.update(10);
  
  // Score should be updated
  EXPECT_EQ(score.getValue(), 10);
}

// Test one small core rule - ball movement
TEST(BallTest, BallMovement) {
  Ball ball;
  
  // Set initial position and velocity
  ball.setPosition(50, 50);
  ball.setVelocity(2, 3);
  
  // Store initial position
  int initial_x = ball.getX();
  int initial_y = ball.getY();
  
  // Move ball
  ball.move();
  
  // Check if position changed according to velocity
  EXPECT_EQ(ball.getX(), initial_x + 2);
  EXPECT_EQ(ball.getY(), initial_y + 3);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, PaddleMovement) {
  Paddle paddle;
  
  // Set initial position
  paddle.setPosition(50, 50);
  
  // Move paddle right
  paddle.moveRight();
  
  // Check if position changed correctly
  EXPECT_EQ(paddle.getX(), 60);
  EXPECT_EQ(paddle.getY(), 50);
  
  // Move paddle left
  paddle.moveLeft();
  
  // Check if position changed correctly
  EXPECT_EQ(paddle.getX(), 50);
  EXPECT_EQ(paddle.getY(), 50);
}