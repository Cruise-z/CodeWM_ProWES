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

bool Collision::detectBallPaddleCollision(const Ball& ball, const Paddle& paddle) const {
  // Get ball and paddle positions and dimensions
  float ball_x = ball.getPositionX();
  float ball_y = ball.getPositionY();
  float ball_radius = 5.0f;  // Assuming ball radius is 5 units
  
  float paddle_x = paddle.getPositionX();
  float paddle_y = paddle.getPositionY();
  float paddle_width = paddle.getWidth();
  float paddle_height = paddle.getHeight();
  
  // Calculate closest point on paddle to ball
  float closest_x = std::max(paddle_x, std::min(ball_x, paddle_x + paddle_width));
  float closest_y = std::max(paddle_y, std::min(ball_y, paddle_y + paddle_height));
  
  // Calculate distance between ball center and closest point
  float distance_x = ball_x - closest_x;
  float distance_y = ball_y - closest_y;
  
  // Calculate squared distance (avoid sqrt for performance)
  float distance_squared = distance_x * distance_x + distance_y * distance_y;
  
  // Compare with squared radius
  return distance_squared < (ball_radius * ball_radius);
}

bool Collision::detectBallBrickCollision(const Ball& ball, const Brick& brick) const {
  // Get ball and brick positions and dimensions
  float ball_x = ball.getPositionX();
  float ball_y = ball.getPositionY();
  float ball_radius = 5.0f;  // Assuming ball radius is 5 units
  
  float brick_x = brick.getPositionX();
  float brick_y = brick.getPositionY();
  float brick_width = brick.getWidth();
  float brick_height = brick.getHeight();
  
  // Only check collision if brick is not destroyed
  if (brick.isDestroyed()) {
    return false;
  }
  
  // Calculate closest point on brick to ball
  float closest_x = std::max(brick_x, std::min(ball_x, brick_x + brick_width));
  float closest_y = std::max(brick_y, std::min(ball_y, brick_y + brick_height));
  
  // Calculate distance between ball center and closest point
  float distance_x = ball_x - closest_x;
  float distance_y = ball_y - closest_y;
  
  // Calculate squared distance (avoid sqrt for performance)
  float distance_squared = distance_x * distance_x + distance_y * distance_y;
  
  // Compare with squared radius
  return distance_squared < (ball_radius * ball_radius);
}

bool Collision::detectBoundaryCollision(const Ball& ball) const {
  // Get ball position and velocity
  float ball_x = ball.getPositionX();
  float ball_y = ball.getPositionY();
  float ball_radius = 5.0f;  // Assuming ball radius is 5 units
  
  // Simple boundary check (assuming window size of 800x600)
  // Left boundary
  if (ball_x - ball_radius <= 0) {
    return true;
  }
  
  // Right boundary
  if (ball_x + ball_radius >= 800) {
    return true;
  }
  
  // Top boundary
  if (ball_y - ball_radius <= 0) {
    return true;
  }
  
  // Bottom boundary (game over condition)
  if (ball_y + ball_radius >= 600) {
    return true;
  }
  
  return false;
}