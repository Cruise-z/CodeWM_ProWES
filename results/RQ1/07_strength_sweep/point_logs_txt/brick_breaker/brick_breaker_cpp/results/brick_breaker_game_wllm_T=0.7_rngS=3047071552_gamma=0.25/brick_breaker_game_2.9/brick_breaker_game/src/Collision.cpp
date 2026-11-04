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
  // Get ball properties
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  
  // Get paddle properties
  int paddle_x = paddle.getX();
  int paddle_y = paddle.getY();
  int paddle_width = paddle.width_;
  int paddle_height = paddle.height_;
  
  // Simple rectangle collision detection
  return checkRectangleOverlap(
    ball_x, ball_y, 10, 10,  // Ball is treated as 10x10 rectangle
    paddle_x, paddle_y, paddle_width, paddle_height
  );
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Get ball properties
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  
  // Get brick properties
  int brick_x = brick.getX();
  int brick_y = brick.getY();
  
  // Simple rectangle collision detection
  return checkRectangleOverlap(
    ball_x, ball_y, 10, 10,  // Ball is treated as 10x10 rectangle
    brick_x, brick_y, 50, 20  // Brick is treated as 50x20 rectangle
  );
}

bool Collision::checkRectangleOverlap(int x1, int y1, int w1, int h1, int x2, int y2, int w2, int h2) const {
  // Check if rectangles overlap
  return (x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2);
}