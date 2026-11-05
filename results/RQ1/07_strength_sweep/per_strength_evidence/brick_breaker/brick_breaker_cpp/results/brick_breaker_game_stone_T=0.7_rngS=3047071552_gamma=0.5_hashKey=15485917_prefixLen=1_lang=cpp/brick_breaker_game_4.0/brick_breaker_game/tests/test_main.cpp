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
  EXPECT_NO_THROW(game.run());
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
  Ball ball;
  Brick brick;
  
  // Set initial positions for collision test
  ball.set_position(10, 10);
  brick.set_position(15, 15);
  brick.set_size(10, 10);
  
  // Move ball towards brick
  ball.set_velocity(1, 1);
  
  // Simulate movement
  ball.move();
  
  // Check if collision is detected
  Collision collision;
  bool collided = collision.detect(ball, brick);
  
  // Since ball is moving diagonally and brick is at (15,15) with size (10,10),
  // collision should be false initially
  EXPECT_FALSE(collided);
  
  // Move ball closer to brick
  ball.set_position(20, 20);
  ball.set_velocity(1, 1);
  ball.move();
  
  // Now collision should be true
  collided = collision.detect(ball, brick);
  EXPECT_TRUE(collided);
}

// Test score updates functionality
TEST(ScoreTest, ScoreUpdate) {
  Score score;
  EXPECT_EQ(score.get_points(), 0);
  
  // Update score
  score.update(10);
  EXPECT_EQ(score.get_points(), 10);
  
  // Update again
  score.update(5);
  EXPECT_EQ(score.get_points(), 15);
}

// Test paddle movement
TEST(PaddleTest, PaddleMovement) {
  Paddle paddle;
  EXPECT_EQ(paddle.get_x(), 0);
  EXPECT_EQ(paddle.get_y(), 0);
  
  // Move paddle
  paddle.move(10, 20);
  EXPECT_EQ(paddle.get_x(), 10);
  EXPECT_EQ(paddle.get_y(), 20);
}

// Test brick destruction
TEST(BrickTest, BrickDestruction) {
  Brick brick;
  EXPECT_TRUE(brick.is_active());
  
  // Destroy brick
  brick.destroy();
  EXPECT_FALSE(brick.is_active());
}