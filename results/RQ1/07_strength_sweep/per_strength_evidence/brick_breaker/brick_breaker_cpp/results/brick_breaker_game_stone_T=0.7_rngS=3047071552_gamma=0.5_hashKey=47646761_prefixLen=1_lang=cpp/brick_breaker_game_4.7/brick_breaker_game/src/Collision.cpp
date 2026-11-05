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
  // Simple axis-aligned bounding box collision detection
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int paddle_x = paddle.getPositionX();
  
  // Assuming paddle width is 50 units for collision calculation
  int paddle_width = 50;
  
  // Check if ball is within paddle's horizontal bounds
  if (ball_x >= paddle_x && ball_x <= paddle_x + paddle_width) {
    // Check if ball is near paddle's vertical position
    // Assuming paddle height is 10 units and ball radius is 5 units
    if (ball_y >= 0 && ball_y <= 10) {
      return true;
    }
  }
  
  return false;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Simple axis-aligned bounding box collision detection
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int brick_x = brick.getPositionX();
  int brick_y = brick.getPositionY();
  
  // Assuming brick size is 40x20 units and ball radius is 5 units
  int brick_width = 40;
  int brick_height = 20;
  
  // Check if ball is within brick's bounding box
  if (ball_x >= brick_x && ball_x <= brick_x + brick_width &&
      ball_y >= brick_y && ball_y <= brick_y + brick_height) {
    return true;
  }
  
  return false;
}