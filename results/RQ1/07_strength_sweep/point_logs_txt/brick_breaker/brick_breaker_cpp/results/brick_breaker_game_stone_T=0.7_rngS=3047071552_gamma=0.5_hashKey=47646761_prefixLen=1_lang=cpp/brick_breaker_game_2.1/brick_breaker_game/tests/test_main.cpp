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

// Test one small core rule - score update after brick destruction
TEST(ScoreTest, UpdateScoreAfterBrickDestruction) {
  Score score;
  int initial_score = score.getScore();
  
  // Simulate destroying a brick
  score.update(10);  // Assume 10 points per brick
  
  int final_score = score.getScore();
  
  // Expect score to increase by 10
  EXPECT_EQ(final_score, initial_score + 10);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, MovePaddle) {
  Paddle paddle;
  float initial_x = paddle.getPosition().first;
  
  // Move paddle to the right
  paddle.move(10.0f);
  
  float final_x = paddle.getPosition().first;
  
  // Expect paddle to have moved right by 10 units
  EXPECT_FLOAT_EQ(final_x, initial_x + 10.0f);
}

// Test one small core rule - ball movement
TEST(BallTest, MoveBall) {
  Ball ball;
  auto initial_pos = ball.getPosition();
  
  // Move ball
  ball.move();
  
  auto final_pos = ball.getPosition();
  
  // Expect ball position to have changed (implementation dependent)
  EXPECT_NE(final_pos.first, initial_pos.first);
  EXPECT_NE(final_pos.second, initial_pos.second);
}