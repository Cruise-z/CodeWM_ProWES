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

bool Collision::detect(const Ball& ball, const Paddle& entity) const {
  // Simple axis-aligned bounding box collision detection
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int paddle_x = entity.getPositionX();
  
  // Assuming ball has a radius of 5 and paddle has width of 60 and height of 10
  // Check if ball's center is within paddle boundaries
  if (ball_x >= paddle_x && ball_x <= paddle_x + 60 &&
      ball_y >= 200 && ball_y <= 210) {
    return true;
  }
  return false;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Simple axis-aligned bounding box collision detection
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int brick_x = brick.getPositionX();
  int brick_y = brick.getPositionY();
  
  // Assuming ball has a radius of 5 and brick has width of 50 and height of 20
  // Check if ball's center is within brick boundaries
  if (ball_x >= brick_x && ball_x <= brick_x + 50 &&
      ball_y >= brick_y && ball_y <= brick_y + 20) {
    return true;
  }
  return false;
}