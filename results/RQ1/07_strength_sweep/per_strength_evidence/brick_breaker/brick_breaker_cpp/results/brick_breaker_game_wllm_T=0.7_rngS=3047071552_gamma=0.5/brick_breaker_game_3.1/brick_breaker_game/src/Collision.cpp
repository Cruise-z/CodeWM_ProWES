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

Collision::Collision() {}

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  float ball_x, ball_y;
  float paddle_x, paddle_y;
  
  ball.getPosition(&ball_x, &ball_y);
  paddle.getPosition(&paddle_x, &paddle_y);
  
  // Simple collision detection: check if ball is close enough to paddle
  float dx = ball_x - paddle_x;
  float dy = ball_y - paddle_y;
  
  // Using squared distance to avoid expensive sqrt operation
  float distance_squared = dx * dx + dy * dy;
  float threshold_squared = kCollisionThreshold * kCollisionThreshold;
  
  return distance_squared <= threshold_squared;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  float ball_x, ball_y;
  float brick_x, brick_y;
  
  ball.getPosition(&ball_x, &ball_y);
  brick.getPosition(&brick_x, &brick_y);
  
  // Simple collision detection: check if ball is close enough to brick
  float dx = ball_x - brick_x;
  float dy = ball_y - brick_y;
  
  // Using squared distance to avoid expensive sqrt operation
  float distance_squared = dx * dx + dy * dy;
  float threshold_squared = kCollisionThreshold * kCollisionThreshold;
  
  return distance_squared <= threshold_squared;
}