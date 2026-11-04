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
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int paddle_x = paddle.getPositionX();
  int paddle_y = paddle.getPositionY();
  int paddle_width = paddle.getWidth();
  int paddle_height = paddle.getHeight();
  
  // Check if ball is within paddle's horizontal bounds
  bool horizontal_collision = (ball_x >= paddle_x && ball_x <= paddle_x + paddle_width);
  
  // Check if ball is within paddle's vertical bounds
  bool vertical_collision = (ball_y >= paddle_y && ball_y <= paddle_y + paddle_height);
  
  // Return true if both horizontal and vertical collisions occur
  return horizontal_collision && vertical_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int brick_x = brick.getPositionX();
  int brick_y = brick.getPositionY();
  int brick_width = brick.getWidth();
  int brick_height = brick.getHeight();
  
  // Check if ball is within brick's horizontal bounds
  bool horizontal_collision = (ball_x >= brick_x && ball_x <= brick_x + brick_width);
  
  // Check if ball is within brick's vertical bounds
  bool vertical_collision = (ball_y >= brick_y && ball_y <= brick_y + brick_height);
  
  // Return true if both horizontal and vertical collisions occur
  return horizontal_collision && vertical_collision;
}