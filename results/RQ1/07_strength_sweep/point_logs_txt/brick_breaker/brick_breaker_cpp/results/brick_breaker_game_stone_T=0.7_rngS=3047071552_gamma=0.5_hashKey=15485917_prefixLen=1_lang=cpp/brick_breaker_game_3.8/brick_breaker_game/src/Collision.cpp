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

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Get ball position and velocity
  int ball_x = ball.get_x();
  int ball_y = ball.get_y();
  int ball_dx = ball.get_dx();
  int ball_dy = ball.get_dy();
  
  // Get brick position and size
  int brick_x = brick.get_x();
  int brick_y = brick.get_y();
  int brick_width = brick.get_width();
  int brick_height = brick.get_height();
  
  // Check if ball is within brick bounds
  // This is a simple axis-aligned bounding box collision check
  if (ball_x >= brick_x && 
      ball_x <= brick_x + brick_width &&
      ball_y >= brick_y && 
      ball_y <= brick_y + brick_height) {
    return true;
  }
  
  // Additional check for cases where ball might have moved past brick
  // This handles cases where the ball's velocity is large enough that it skips over the brick
  // But for simplicity in this basic implementation, we assume the basic AABB check is sufficient
  
  return false;
}