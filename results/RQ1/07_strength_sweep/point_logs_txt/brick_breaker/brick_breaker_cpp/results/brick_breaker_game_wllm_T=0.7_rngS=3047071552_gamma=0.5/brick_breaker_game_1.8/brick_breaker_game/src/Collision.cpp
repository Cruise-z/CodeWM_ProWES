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
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int brick_x = entity.getPositionX();
  int brick_y = entity.getPositionY();
  
  // Simple AABB collision detection
  return (ball_x + kCollisionThreshold >= brick_x &&
          ball_x - kCollisionThreshold <= brick_x + kCollisionThreshold &&
          ball_y + kCollisionThreshold >= brick_y &&
          ball_y - kCollisionThreshold <= brick_y + kCollisionThreshold);
}

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int paddle_x = paddle.getPositionX();
  
  // Simple AABB collision detection with paddle
  // Assuming paddle has fixed height and width (we'll use constants for simplicity)
  const int kPaddleWidth = 60;
  const int kPaddleHeight = 10;
  
  return (ball_x >= paddle_x &&
          ball_x <= paddle_x + kPaddleWidth &&
          ball_y >= 200 && // Assuming paddle Y position is 200
          ball_y <= 200 + kPaddleHeight);
}