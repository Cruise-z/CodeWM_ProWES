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
  float ball_x = ball.getPositionX();
  float ball_y = ball.getPositionY();
  float paddle_x = paddle.getPositionX();
  float paddle_y = paddle.getPositionY();
  
  // Simple axis-aligned bounding box collision detection
  // Assuming ball and paddle have roughly the same width/height for simplicity
  return (ball_x >= paddle_x - kCollisionThreshold &&
          ball_x <= paddle_x + kCollisionThreshold &&
          ball_y >= paddle_y - kCollisionThreshold &&
          ball_y <= paddle_y + kCollisionThreshold);
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  float ball_x = ball.getPositionX();
  float ball_y = ball.getPositionY();
  float brick_x = brick.getPositionX();
  float brick_y = brick.getPositionY();
  
  // Simple axis-aligned bounding box collision detection
  return (ball_x >= brick_x - kCollisionThreshold &&
          ball_x <= brick_x + kCollisionThreshold &&
          ball_y >= brick_y - kCollisionThreshold &&
          ball_y <= brick_y + kCollisionThreshold);
}