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

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Get ball bounds
  float ball_left = ball.get_x();
  float ball_right = ball.get_x() + 1.0f;  // Assuming ball radius is 0.5, so width is 1.0
  float ball_top = ball.get_y();
  float ball_bottom = ball.get_y() + 1.0f;  // Assuming ball radius is 0.5, so height is 1.0

  // Get brick bounds
  int brick_left = brick.get_x();
  int brick_right = brick.get_x() + brick.get_width();
  int brick_top = brick.get_y();
  int brick_bottom = brick.get_y() + brick.get_height();

  // Check if ball and brick overlap
  return (ball_right > brick_left && 
          ball_left < brick_right && 
          ball_bottom > brick_top && 
          ball_top < brick_bottom);
}