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
  // Get ball position and size
  int ball_x = ball.get_x();
  int ball_y = ball.get_y();
  
  // Get brick position and size
  int brick_x = brick.get_x();
  int brick_y = brick.get_y();
  int brick_width = brick.get_width();
  int brick_height = brick.get_height();
  
  // Check if ball is within brick bounds
  // Ball center is at (ball_x, ball_y)
  // We assume ball has a radius of 1 for collision detection
  return (ball_x >= brick_x && 
          ball_x <= brick_x + brick_width &&
          ball_y >= brick_y && 
          ball_y <= brick_y + brick_height);
}