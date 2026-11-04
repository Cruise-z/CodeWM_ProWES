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

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  // Simple axis-aligned bounding box collision detection
  // Assume ball and paddle have a width and height
  const int ball_radius = 5;  // Assuming ball radius of 5 units
  const int paddle_width = 100;  // Assuming paddle width of 100 units
  const int paddle_height = 10;  // Assuming paddle height of 10 units
  
  // Calculate ball center position
  const int ball_center_x = ball.getX();
  const int ball_center_y = ball.getY();
  
  // Calculate paddle boundaries
  const int paddle_left = paddle.getX();
  const int paddle_right = paddle.getX() + paddle_width;
  const int paddle_top = paddle.getY();
  const int paddle_bottom = paddle.getY() + paddle_height;
  
  // Check if ball is within paddle x-range
  if (ball_center_x >= paddle_left && ball_center_x <= paddle_right) {
    // Check if ball is within paddle y-range
    if (ball_center_y >= paddle_top && ball_center_y <= paddle_bottom) {
      return true;
    }
  }
  
  return false;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Simple axis-aligned bounding box collision detection
  // Assume ball and brick have a width and height
  const int ball_radius = 5;  // Assuming ball radius of 5 units
  const int brick_width = 50;  // Assuming brick width of 50 units
  const int brick_height = 20;  // Assuming brick height of 20 units
  
  // Calculate ball center position
  const int ball_center_x = ball.getX();
  const int ball_center_y = ball.getY();
  
  // Calculate brick boundaries
  const int brick_left = brick.getX();
  const int brick_right = brick.getX() + brick_width;
  const int brick_top = brick.getY();
  const int brick_bottom = brick.getY() + brick_height;
  
  // Check if ball is within brick x-range
  if (ball_center_x >= brick_left && ball_center_x <= brick_right) {
    // Check if ball is within brick y-range
    if (ball_center_y >= brick_top && ball_center_y <= brick_bottom) {
      return true;
    }
  }
  
  return false;
}

bool Collision::detect(const Paddle& paddle, const Brick& brick) const {
  // This method is not used in the current game logic
  // But implemented for completeness
  // Simple axis-aligned bounding box collision detection
  const int paddle_width = 100;  // Assuming paddle width of 100 units
  const int paddle_height = 10;  // Assuming paddle height of 10 units
  const int brick_width = 50;  // Assuming brick width of 50 units
  const int brick_height = 20;  // Assuming brick height of 20 units
  
  // Calculate paddle boundaries
  const int paddle_left = paddle.getX();
  const int paddle_right = paddle.getX() + paddle_width;
  const int paddle_top = paddle.getY();
  const int paddle_bottom = paddle.getY() + paddle_height;
  
  // Calculate brick boundaries
  const int brick_left = brick.getX();
  const int brick_right = brick.getX() + brick_width;
  const int brick_top = brick.getY();
  const int brick_bottom = brick.getY() + brick_height;
  
  // Check for overlap
  if (paddle_left < brick_right && paddle_right > brick_left &&
      paddle_top < brick_bottom && paddle_bottom > brick_top) {
    return true;
  }
  
  return false;
}