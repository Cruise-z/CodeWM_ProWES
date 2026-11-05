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

Collision::Collision() {}

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  // Calculate ball's center coordinates
  int ball_center_x = ball.getX();
  int ball_center_y = ball.getY();
  
  // Calculate paddle boundaries
  int paddle_left = paddle.getX();
  int paddle_right = paddle.getX() + kPaddleWidth;
  int paddle_top = paddle.getY();
  int paddle_bottom = paddle.getY() + kPaddleHeight;
  
  // Check if ball is within paddle's horizontal range
  if (ball_center_x >= paddle_left && ball_center_x <= paddle_right) {
    // Check if ball is within paddle's vertical range
    if (ball_center_y >= paddle_top && ball_center_y <= paddle_bottom) {
      return true;
    }
  }
  
  return false;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Calculate ball's center coordinates
  int ball_center_x = ball.getX();
  int ball_center_y = ball.getY();
  
  // Calculate brick boundaries
  int brick_left = brick.getX();
  int brick_right = brick.getX() + kBrickWidth;
  int brick_top = brick.getY();
  int brick_bottom = brick.getY() + kBrickHeight;
  
  // Check if ball is within brick's horizontal range
  if (ball_center_x >= brick_left && ball_center_x <= brick_right) {
    // Check if ball is within brick's vertical range
    if (ball_center_y >= brick_top && ball_center_y <= brick_bottom) {
      return true;
    }
  }
  
  return false;
}