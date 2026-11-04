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
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int paddle_x = paddle.getPositionX();
  int paddle_y = paddle.getPositionY();
  
  // Simple axis-aligned bounding box collision detection
  // Check if ball and paddle overlap horizontally and vertically
  if (ball_x >= paddle_x && ball_x <= paddle_x + 50 &&  // Assuming paddle width is 50
      ball_y >= paddle_y && ball_y <= paddle_y + 10) {  // Assuming paddle height is 10
    return true;
  }
  
  return false;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int brick_x = brick.getPositionX();
  int brick_y = brick.getPositionY();
  
  // Simple axis-aligned bounding box collision detection
  // Check if ball and brick overlap horizontally and vertically
  if (ball_x >= brick_x && ball_x <= brick_x + 20 &&  // Assuming brick width is 20
      ball_y >= brick_y && ball_y <= brick_y + 10) {  // Assuming brick height is 10
    return true;
  }
  
  return false;
}