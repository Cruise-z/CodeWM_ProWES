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

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  auto ball_pos = ball.getPosition();
  auto paddle_pos = paddle.getPosition();
  
  // Simple collision detection: check if ball is within paddle bounds
  // We use the collision threshold to define how close the ball needs to be
  // to be considered a collision
  int dx = ball_pos.first - paddle_pos.first;
  int dy = ball_pos.second - paddle_pos.second;
  
  // Check if the ball is within the paddle's vertical range
  // and within the horizontal range defined by the collision threshold
  return (dy >= 0 && dy <= kCollisionThreshold) &&
         (dx >= -kCollisionThreshold && dx <= kCollisionThreshold);
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Simple collision detection: check if ball is within brick bounds
  int dx = ball_pos.first - brick_pos.first;
  int dy = ball_pos.second - brick_pos.second;
  
  // Check if the ball is within the brick's area
  // Using collision threshold for both x and y dimensions
  return (dx >= -kCollisionThreshold && dx <= kCollisionThreshold) &&
         (dy >= -kCollisionThreshold && dy <= kCollisionThreshold);
}