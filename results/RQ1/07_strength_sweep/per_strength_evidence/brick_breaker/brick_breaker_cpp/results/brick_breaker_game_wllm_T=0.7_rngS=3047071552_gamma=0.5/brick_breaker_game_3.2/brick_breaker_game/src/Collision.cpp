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

/// @brief Constructs a new Collision instance
Collision::Collision() {}

/// @brief Detects collision between ball and paddle
/// @param ball The ball instance
/// @param paddle The paddle instance
/// @return True if collision is detected, false otherwise
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  auto ball_pos = ball.getPosition();
  auto paddle_pos = paddle.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  // Check if ball's x coordinate is within paddle's x range
  bool x_collision = (ball_pos.first >= paddle_pos.first - kCollisionThreshold) &&
                     (ball_pos.first <= paddle_pos.first + kCollisionThreshold);
  
  // Check if ball's y coordinate is within paddle's y range
  bool y_collision = (ball_pos.second >= paddle_pos.second - kCollisionThreshold) &&
                     (ball_pos.second <= paddle_pos.second + kCollisionThreshold);
  
  return x_collision && y_collision;
}

/// @brief Detects collision between ball and brick
/// @param ball The ball instance
/// @param brick The brick instance
/// @return True if collision is detected, false otherwise
bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Skip collision detection if brick is destroyed
  if (!brick.isAlive()) {
    return false;
  }
  
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  // Check if ball's x coordinate is within brick's x range
  bool x_collision = (ball_pos.first >= brick_pos.first - kCollisionThreshold) &&
                     (ball_pos.first <= brick_pos.first + kCollisionThreshold);
  
  // Check if ball's y coordinate is within brick's y range
  bool y_collision = (ball_pos.second >= brick_pos.second - kCollisionThreshold) &&
                     (ball_pos.second <= brick_pos.second + kCollisionThreshold);
  
  return x_collision && y_collision;
}