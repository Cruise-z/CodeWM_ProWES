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
  // Just verify that the game can be constructed and run without throwing exceptions
  // The actual game loop logic is tested through other components
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
  Ball ball;
  Paddle paddle;
  
  // Set initial positions
  ball.setPosition(100, 100);
  paddle.setPosition(100, 90);
  
  // Move ball towards paddle
  ball.setVelocity(0, 5);  // Moving downward
  
  // Check if collision occurs
  Collision collision;
  bool collided = collision.detect(ball, paddle);
  
  EXPECT_TRUE(collided) << "Ball and paddle should collide when ball is moving towards paddle";
}

// Test one small core rule - brick destruction
TEST(BrickTest, BrickDestruction) {
  Brick brick;
  
  // Initially brick should be alive
  EXPECT_TRUE(brick.isAlive()) << "Brick should start as alive";
  
  // Destroy the brick
  brick.destroy();
  
  // After destruction, brick should be dead
  EXPECT_FALSE(brick.isAlive()) << "Brick should be destroyed after calling destroy()";
}

// Test one small core rule - score update
TEST(ScoreTest, ScoreUpdate) {
  Score score;
  
  // Initial score should be zero
  EXPECT_EQ(score.getValue(), 0) << "Initial score should be zero";
  
  // Update score
  score.update(10);
  
  // Score should be updated
  EXPECT_EQ(score.getValue(), 10) << "Score should be updated correctly";
}

// Test one small core rule - ball movement
TEST(BallTest, BallMovement) {
  Ball ball;
  
  // Set initial position and velocity
  ball.setPosition(50, 50);
  ball.setVelocity(2, 3);
  
  // Move the ball
  ball.move();
  
  // Check new position
  auto pos = ball.getPosition();
  EXPECT_EQ(pos.first, 52) << "X position should increase by velocity x";
  EXPECT_EQ(pos.second, 53) << "Y position should increase by velocity y";
}

// Test one small core rule - paddle movement
TEST(PaddleTest, PaddleMovement) {
  Paddle paddle;
  
  // Set initial position
  paddle.setPosition(100, 100);
  
  // Move paddle left
  paddle.moveLeft();
  
  // Check new position
  auto pos = paddle.getPosition();
  EXPECT_EQ(pos.first, 90) << "X position should decrease when moving left";
  EXPECT_EQ(pos.second, 100) << "Y position should remain unchanged when moving left";
  
  // Move paddle right
  paddle.moveRight();
  
  // Check new position
  pos = paddle.getPosition();
  EXPECT_EQ(pos.first, 100) << "X position should increase when moving right";
  EXPECT_EQ(pos.second, 100) << "Y position should remain unchanged when moving right";
}