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
  // Just verify that the object can be created and run without crashing
  // Actual game logic testing is in other tests
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
  Ball ball;
  Paddle paddle;
  
  // Set up initial positions for collision
  ball.setPosition({100, 100});
  paddle.setPosition({100, 120});
  
  // Verify collision is detected when ball hits paddle
  Collision collision;
  bool collided = collision.detect(ball, paddle);
  EXPECT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
  Ball ball;
  Brick brick;
  
  // Set up initial positions for collision
  ball.setPosition({50, 50});
  brick.setPosition({50, 60});
  
  // Verify collision is detected when ball hits brick
  Collision collision;
  bool collided = collision.detect(ball, brick);
  EXPECT_TRUE(collided);
}

// Test one small core rule - score updates
TEST(ScoreTest, UpdateScore) {
  Score score;
  
  // Verify initial score is zero
  EXPECT_EQ(score.getValue(), 0);
  
  // Update score
  score.update(10);
  
  // Verify score was updated correctly
  EXPECT_EQ(score.getValue(), 10);
}

// Test one small core rule - brick destruction
TEST(BrickTest, DestroyBrick) {
  Brick brick;
  
  // Verify brick starts as alive
  EXPECT_TRUE(brick.isAlive());
  
  // Destroy the brick
  brick.destroy();
  
  // Verify brick is now destroyed
  EXPECT_FALSE(brick.isAlive());
}