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
  float ball_x = ball.getPositionX();
  float ball_y = ball.getPositionY();
  float paddle_x = paddle.getPositionX();
  float paddle_y = paddle.getPositionY();
  float paddle_width = paddle.getWidth();
  float paddle_height = paddle.getHeight();
  
  // Simple axis-aligned bounding box collision detection
  return (ball_x >= paddle_x && 
          ball_x <= paddle_x + paddle_width &&
          ball_y >= paddle_y && 
          ball_y <= paddle_y + paddle_height);
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  float ball_x = ball.getPositionX();
  float ball_y = ball.getPositionY();
  float brick_x = brick.getPositionX();
  float brick_y = brick.getPositionY();
  float brick_width = brick.getWidth();
  float brick_height = brick.getHeight();
  
  // Simple axis-aligned bounding box collision detection
  return (ball_x >= brick_x && 
          ball_x <= brick_x + brick_width &&
          ball_y >= brick_y && 
          ball_y <= brick_y + brick_height);
}