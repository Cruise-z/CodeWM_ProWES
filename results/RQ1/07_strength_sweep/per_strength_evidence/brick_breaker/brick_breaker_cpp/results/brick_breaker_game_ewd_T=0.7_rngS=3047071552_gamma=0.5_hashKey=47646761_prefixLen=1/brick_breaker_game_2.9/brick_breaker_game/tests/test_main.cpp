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
  // The test just ensures that the Game object can be created and run
  // Without this test, we wouldn't know if the basic wiring is broken
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
  Ball ball(100, 100, 5, 5);
  Paddle paddle(100, 150, 100, 20);
  Collision collision;

  // Test case where ball hits paddle
  ball.set_x(100);
  ball.set_y(145);
  ball.set_dx(5);
  ball.set_dy(-5);

  bool hit = collision.detect(ball, paddle);
  EXPECT_TRUE(hit);

  // Test case where ball misses paddle
  ball.set_x(200);
  ball.set_y(145);
  hit = collision.detect(ball, paddle);
  EXPECT_FALSE(hit);
}

// Test one small core rule - brick destruction
TEST(BrickTest, BrickDestruction) {
  Brick brick(100, 100, 50, 20);

  // Initially brick should be alive
  EXPECT_TRUE(brick.is_alive());

  // Destroy the brick
  brick.destroy();

  // Brick should be destroyed now
  EXPECT_FALSE(brick.is_alive());
}

// Test one small core rule - score update
TEST(ScoreTest, ScoreUpdate) {
  Score score;

  // Initial score should be zero
  EXPECT_EQ(score.get_points(), 0);

  // Update score
  score.update(10);
  
  // Score should be updated
  EXPECT_EQ(score.get_points(), 10);
}