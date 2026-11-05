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

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  // Get ball position and velocity
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int ball_vx = ball.getVelocityX();
  int ball_vy = ball.getVelocityY();
  
  // Get paddle position
  int paddle_x = paddle.getX();
  int paddle_y = paddle.getY();
  
  // Check if ball is moving towards paddle (negative y velocity)
  // and if ball is within paddle's horizontal range
  if (ball_vy < 0 && 
      ball_x >= paddle_x && 
      ball_x <= paddle_x + kPaddleWidth &&
      ball_y >= paddle_y - kBallSize &&
      ball_y <= paddle_y + kPaddleHeight) {
    return true;
  }
  
  return false;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Get ball position
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  
  // Get brick position
  int brick_x = brick.getX();
  int brick_y = brick.getY();
  
  // Check if ball collides with brick
  if (ball_x >= brick_x && 
      ball_x <= brick_x + kBrickWidth &&
      ball_y >= brick_y && 
      ball_y <= brick_y + kBrickHeight) {
    return true;
  }
  
  return false;
}