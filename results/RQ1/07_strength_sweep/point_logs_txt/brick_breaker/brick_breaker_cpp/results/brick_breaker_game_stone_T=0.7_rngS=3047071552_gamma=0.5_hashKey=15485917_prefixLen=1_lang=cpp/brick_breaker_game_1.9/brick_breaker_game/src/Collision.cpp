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
  // Assuming paddle and ball have width and height
  // For simplicity, we'll treat them as rectangles
  const int ball_right = ball.getX() + 10;  // Assuming ball width is 10
  const int ball_left = ball.getX();
  const int ball_bottom = ball.getY() + 10; // Assuming ball height is 10
  const int ball_top = ball.getY();
  
  const int paddle_right = paddle.getX() + 50;  // Assuming paddle width is 50
  const int paddle_left = paddle.getX();
  const int paddle_bottom = paddle.getY() + 10; // Assuming paddle height is 10
  const int paddle_top = paddle.getY();
  
  // Check if rectangles overlap
  return ball_right > paddle_left && 
         ball_left < paddle_right && 
         ball_bottom > paddle_top && 
         ball_top < paddle_bottom;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Simple axis-aligned bounding box collision detection
  // Assuming brick and ball have width and height
  // For simplicity, we'll treat them as rectangles
  const int ball_right = ball.getX() + 10;  // Assuming ball width is 10
  const int ball_left = ball.getX();
  const int ball_bottom = ball.getY() + 10; // Assuming ball height is 10
  const int ball_top = ball.getY();
  
  const int brick_right = brick.getX() + 40;  // Assuming brick width is 40
  const int brick_left = brick.getX();
  const int brick_bottom = brick.getY() + 20; // Assuming brick height is 20
  const int brick_top = brick.getY();
  
  // Check if rectangles overlap
  return ball_right > brick_left && 
         ball_left < brick_right && 
         ball_bottom > brick_top && 
         ball_top < brick_bottom;
}