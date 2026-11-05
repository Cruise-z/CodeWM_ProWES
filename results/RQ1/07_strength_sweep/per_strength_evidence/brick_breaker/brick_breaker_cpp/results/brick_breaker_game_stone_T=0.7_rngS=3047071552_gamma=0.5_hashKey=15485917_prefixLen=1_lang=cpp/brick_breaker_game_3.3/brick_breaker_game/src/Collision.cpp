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
  auto ball_pos = ball.getPosition();
  auto paddle_pos = paddle.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  // Check if ball's x position is within paddle's x boundaries
  bool x_collision = (ball_pos.first >= paddle_pos.first - kCollisionThreshold) &&
                     (ball_pos.first <= paddle_pos.first + kCollisionThreshold);
  
  // Check if ball's y position is within paddle's y boundaries
  bool y_collision = (ball_pos.second >= paddle_pos.second - kCollisionThreshold) &&
                     (ball_pos.second <= paddle_pos.second + kCollisionThreshold);
  
  return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  // Check if ball's x position is within brick's x boundaries
  bool x_collision = (ball_pos.first >= brick_pos.first - kCollisionThreshold) &&
                     (ball_pos.first <= brick_pos.first + kCollisionThreshold);
  
  // Check if ball's y position is within brick's y boundaries
  bool y_collision = (ball_pos.second >= brick_pos.second - kCollisionThreshold) &&
                     (ball_pos.second <= brick_pos.second + kCollisionThreshold);
  
  return x_collision && y_collision;
}