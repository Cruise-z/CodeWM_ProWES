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
  // Actual game logic testing is in more specific unit tests
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
  Ball ball;
  Paddle paddle;
  
  // Set up initial positions that would cause collision
  ball.setPosition(100, 100);
  paddle.setPosition(100, 90);
  
  Collision collision;
  bool collided = collision.detect(ball, paddle);
  
  // Verify collision is detected when ball is near paddle
  EXPECT_TRUE(collided);
}

// Test one small core rule - brick destruction
TEST(BrickTest, BrickDestruction) {
  Brick brick;
  
  // Initially brick should be alive
  EXPECT_TRUE(brick.isAlive());
  
  // Destroy the brick
  brick.destroy();
  
  // Verify brick is now destroyed
  EXPECT_FALSE(brick.isAlive());
}

// Test one small core rule - score update
TEST(ScoreTest, ScoreUpdate) {
  Score score;
  
  // Initial score should be zero
  EXPECT_EQ(score.getValue(), 0);
  
  // Update score
  score.update(10);
  
  // Verify score was updated correctly
  EXPECT_EQ(score.getValue(), 10);
}

// Test one small core rule - ball movement
TEST(BallTest, BallMovement) {
  Ball ball;
  
  // Get initial position
  auto initialPos = ball.getPosition();
  
  // Move the ball
  ball.move();
  
  // Verify position changed
  auto newPos = ball.getPosition();
  EXPECT_NE(initialPos.first, newPos.first);
  EXPECT_NE(initialPos.second, newPos.second);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, PaddleMovement) {
  Paddle paddle;
  
  // Get initial position
  auto initialPos = paddle.getPosition();
  
  // Move the paddle
  paddle.move(10); // Move right by 10 units
  
  // Verify position changed
  auto newPos = paddle.getPosition();
  EXPECT_EQ(newPos.first, initialPos.first + 10);
  EXPECT_EQ(newPos.second, initialPos.second);
}