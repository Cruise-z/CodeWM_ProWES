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
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  // Simple axis-aligned bounding box collision detection
  int ball_left = ball.get_x() - ball.get_radius();
  int ball_right = ball.get_x() + ball.get_radius();
  int ball_top = ball.get_y() - ball.get_radius();
  int ball_bottom = ball.get_y() + ball.get_radius();
  
  int paddle_left = paddle.get_x();
  int paddle_right = paddle.get_x() + paddle.get_width();
  int paddle_top = paddle.get_y();
  int paddle_bottom = paddle.get_y() + paddle.get_height();
  
  // Check if rectangles overlap
  return ball_right > paddle_left && 
         ball_left < paddle_right && 
         ball_bottom > paddle_top && 
         ball_top < paddle_bottom;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Simple axis-aligned bounding box collision detection
  int ball_left = ball.get_x() - ball.get_radius();
  int ball_right = ball.get_x() + ball.get_radius();
  int ball_top = ball.get_y() - ball.get_radius();
  int ball_bottom = ball.get_y() + ball.get_radius();
  
  int brick_left = brick.get_x();
  int brick_right = brick.get_x() + brick.get_width();
  int brick_top = brick.get_y();
  int brick_bottom = brick.get_y() + brick.get_height();
  
  // Check if rectangles overlap
  return ball_right > brick_left && 
         ball_left < brick_right && 
         ball_bottom > brick_top && 
         ball_top < brick_bottom;
}