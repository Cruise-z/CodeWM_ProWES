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

Collision::Collision() {
  // Constructor initializes the collision detector with default settings
}

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  // Get ball and paddle properties
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int ball_dx = ball.getDX();
  int ball_dy = ball.getDY();
  
  int paddle_x = paddle.getX();
  int paddle_y = paddle.getY();
  int paddle_width = paddle.getWidth();
  int paddle_height = paddle.getHeight();
  
  // Simple collision detection between ball and paddle
  // Check if ball's bounding box intersects with paddle's bounding box
  return detect(ball_x, ball_y, 10, 10,  // Assuming ball is 10x10 pixels
                paddle_x, paddle_y, paddle_width, paddle_height);
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Get ball and brick properties
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  
  int brick_x = brick.getX();
  int brick_y = brick.getY();
  int brick_width = brick.getWidth();
  int brick_height = brick.getHeight();
  
  // Simple collision detection between ball and brick
  // Check if ball's bounding box intersects with brick's bounding box
  return detect(ball_x, ball_y, 10, 10,  // Assuming ball is 10x10 pixels
                brick_x, brick_y, brick_width, brick_height);
}

bool Collision::detect(int x1, int y1, int width1, int height1,
                       int x2, int y2, int width2, int height2) const {
  // Simple axis-aligned bounding box (AABB) collision detection
  // Check if rectangles overlap
  return (x1 < x2 + width2 && x1 + width1 > x2 &&
          y1 < y2 + height2 && y1 + height1 > y2);
}