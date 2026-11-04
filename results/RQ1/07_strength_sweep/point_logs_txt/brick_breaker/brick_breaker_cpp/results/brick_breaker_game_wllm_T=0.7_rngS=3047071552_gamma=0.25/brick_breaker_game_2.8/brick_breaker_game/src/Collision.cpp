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

#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
  float ballX = ball.getX();
  float ballY = ball.getY();
  float ballRadius = ball.getRadius();
  
  float paddleX = paddle.getX();
  float paddleY = paddle.getY();
  float paddleWidth = paddle.getWidth();
  float paddleHeight = paddle.getHeight();
  
  // Check if ball is within paddle's horizontal bounds
  bool horizontalCollision = (ballX + ballRadius >= paddleX) && 
                             (ballX - ballRadius <= paddleX + paddleWidth);
  
  // Check if ball is within paddle's vertical bounds
  bool verticalCollision = (ballY + ballRadius >= paddleY) && 
                           (ballY - ballRadius <= paddleY + paddleHeight);
  
  return horizontalCollision && verticalCollision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) {
  float ballX = ball.getX();
  float ballY = ball.getY();
  float ballRadius = ball.getRadius();
  
  float brickX = brick.getX();
  float brickY = brick.getY();
  float brickWidth = brick.getWidth();
  float brickHeight = brick.getHeight();
  
  // Check if brick is destroyed
  if (brick.isDestroyed()) {
    return false;
  }
  
  // Check if ball is within brick's horizontal bounds
  bool horizontalCollision = (ballX + ballRadius >= brickX) && 
                             (ballX - ballRadius <= brickX + brickWidth);
  
  // Check if ball is within brick's vertical bounds
  bool verticalCollision = (ballY + ballRadius >= brickY) && 
                           (ballY - ballRadius <= brickY + brickHeight);
  
  return horizontalCollision && verticalCollision;
}

// Detect collision between ball and walls (left/right/top/bottom)
bool Collision::detectWallCollision(const Ball& ball) {
  float ballX = ball.getX();
  float ballY = ball.getY();
  float ballRadius = ball.getRadius();
  
  // Screen dimensions - these should be defined elsewhere or passed in
  const float screenWidth = 800.0f;
  const float screenHeight = 600.0f;
  
  // Check if ball hits any wall
  return (ballX - ballRadius <= 0) || 
         (ballX + ballRadius >= screenWidth) ||
         (ballY - ballRadius <= 0) || 
         (ballY + ballRadius >= screenHeight);
}