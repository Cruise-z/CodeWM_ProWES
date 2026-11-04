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

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  // Get ball position
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  
  // Get paddle position and dimensions
  int paddle_x = paddle.getPositionX();
  int paddle_y = paddle.getPositionY();
  int paddle_width = Paddle::kWidth_;
  int paddle_height = Paddle::kHeight_;
  
  // Simple axis-aligned bounding box collision detection
  // Check if ball's x-coordinate is within paddle's x-range
  bool x_collision = (ball_x >= paddle_x && ball_x <= paddle_x + paddle_width);
  
  // Check if ball's y-coordinate is within paddle's y-range
  bool y_collision = (ball_y >= paddle_y && ball_y <= paddle_y + paddle_height);
  
  // Return true if both x and y collisions occurred
  return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Get ball position
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  
  // Get brick position and dimensions
  int brick_x = brick.getPositionX();
  int brick_y = brick.getPositionY();
  int brick_width = Brick::kWidth_;
  int brick_height = Brick::kHeight_;
  
  // Simple axis-aligned bounding box collision detection
  // Check if ball's x-coordinate is within brick's x-range
  bool x_collision = (ball_x >= brick_x && ball_x <= brick_x + brick_width);
  
  // Check if ball's y-coordinate is within brick's y-range
  bool y_collision = (ball_y >= brick_y && ball_y <= brick_y + brick_height);
  
  // Return true if both x and y collisions occurred
  return x_collision && y_collision;
}