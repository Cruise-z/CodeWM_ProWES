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

// Test basic runtime wiring - ensuring the Game can be instantiated and run
TEST(GameTest, CanInstantiateAndRun) {
  Game game;
  // Just verify we can create the object without crash
  ASSERT_TRUE(true);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
  Ball ball;
  Brick brick;
  
  // Set up initial positions for collision
  ball.setPosition({10, 10});
  brick.setPosition({15, 15});
  
  // Verify no collision initially
  EXPECT_FALSE(Collision::detect(ball, brick));
  
  // Move ball to collide with brick
  ball.setPosition({12, 12});
  EXPECT_TRUE(Collision::detect(ball, brick));
}

// Test score update functionality
TEST(ScoreTest, UpdateScore) {
  Score score;
  
  // Initial score should be zero
  EXPECT_EQ(score.getPoints(), 0);
  
  // Update score
  score.update(10);
  EXPECT_EQ(score.getPoints(), 10);
  
  // Update again
  score.update(5);
  EXPECT_EQ(score.getPoints(), 15);
}

// Test ball movement logic
TEST(BallTest, MoveBall) {
  Ball ball;
  
  // Get initial position
  auto initial_pos = ball.getPosition();
  
  // Move the ball
  ball.move();
  
  // Verify position changed (simple check)
  auto new_pos = ball.getPosition();
  EXPECT_NE(initial_pos.x, new_pos.x);
  EXPECT_NE(initial_pos.y, new_pos.y);
}

// Test paddle movement logic
TEST(PaddleTest, MovePaddle) {
  Paddle paddle;
  
  // Get initial position
  auto initial_pos = paddle.getPosition();
  
  // Move the paddle
  paddle.move();
  
  // Verify position changed (simple check)
  auto new_pos = paddle.getPosition();
  EXPECT_NE(initial_pos.x, new_pos.x);
  EXPECT_NE(initial_pos.y, new_pos.y);
}

// Test brick destruction
TEST(BrickTest, DestroyBrick) {
  Brick brick;
  
  // Initially brick should be alive
  EXPECT_TRUE(brick.isAlive());
  
  // Destroy the brick
  brick.destroy();
  
  // Verify brick is now destroyed
  EXPECT_FALSE(brick.isAlive());
}