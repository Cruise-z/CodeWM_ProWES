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

Collision::Collision() = default;

bool Collision::detect(const Ball& ball, const Brick& entity) const {
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int brick_x = entity.getX();
  int brick_y = entity.getY();
  
  // Calculate distance between ball and brick centers
  int dx = ball_x - brick_x;
  int dy = ball_y - brick_y;
  
  // Use squared distance to avoid expensive sqrt operation
  int distance_squared = dx * dx + dy * dy;
  
  // Compare with squared collision threshold
  int threshold_squared = kCollisionThreshold * kCollisionThreshold;
  
  return distance_squared <= threshold_squared;
}

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int paddle_x = paddle.getX();
  int paddle_y = paddle.getY();
  
  // Simple AABB collision detection
  // Check if ball's x coordinate is within paddle's x range
  bool x_collision = (ball_x >= paddle_x && ball_x <= paddle_x + paddle.width_);
  
  // Check if ball's y coordinate is within paddle's y range
  bool y_collision = (ball_y >= paddle_y && ball_y <= paddle_y + paddle.height_);
  
  return x_collision && y_collision;
}