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
  float ball_x = ball.getX();
  float ball_y = ball.getY();
  float paddle_x = paddle.getX();
  float paddle_y = paddle.getY();
  float paddle_width = paddle.getWidth();
  float paddle_height = paddle.getHeight();
  
  // Check if ball is within paddle's horizontal bounds
  bool horizontal_collision = (ball_x >= paddle_x && ball_x <= paddle_x + paddle_width);
  
  // Check if ball is within paddle's vertical bounds
  bool vertical_collision = (ball_y >= paddle_y && ball_y <= paddle_y + paddle_height);
  
  return horizontal_collision && vertical_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  float ball_x = ball.getX();
  float ball_y = ball.getY();
  float brick_x = brick.getX();
  float brick_y = brick.getY();
  float brick_width = brick.getWidth();
  float brick_height = brick.getHeight();
  
  // Check if ball is within brick's horizontal bounds
  bool horizontal_collision = (ball_x >= brick_x && ball_x <= brick_x + brick_width);
  
  // Check if ball is within brick's vertical bounds
  bool vertical_collision = (ball_y >= brick_y && ball_y <= brick_y + brick_height);
  
  return horizontal_collision && vertical_collision;
}

bool Collision::detect(const Paddle& paddle, const Brick& brick) const {
  float paddle_x = paddle.getX();
  float paddle_y = paddle.getY();
  float paddle_width = paddle.getWidth();
  float paddle_height = paddle.getHeight();
  float brick_x = brick.getX();
  float brick_y = brick.getY();
  float brick_width = brick.getWidth();
  float brick_height = brick.getHeight();
  
  // Check if paddles horizontal bounds overlap with bricks horizontal bounds
  bool horizontal_overlap = (paddle_x < brick_x + brick_width) && (paddle_x + paddle_width > brick_x);
  
  // Check if paddles vertical bounds overlap with bricks vertical bounds
  bool vertical_overlap = (paddle_y < brick_y + brick_height) && (paddle_y + paddle_height > brick_y);
  
  return horizontal_overlap && vertical_overlap;
}