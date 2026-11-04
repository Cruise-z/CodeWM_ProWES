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
  // Simple axis-aligned bounding box collision detection
  int ball_left = ball.getX() - 5;   // Assuming ball radius of 5
  int ball_right = ball.getX() + 5;
  int ball_top = ball.getY() - 5;
  int ball_bottom = ball.getY() + 5;
  
  int paddle_left = paddle.getX() - 25;  // Assuming paddle width of 50
  int paddle_right = paddle.getX() + 25;
  int paddle_top = paddle.getY() - 5;   // Assuming paddle height of 10
  int paddle_bottom = paddle.getY() + 5;
  
  // Check if rectangles overlap
  return ball_right > paddle_left &&
         ball_left < paddle_right &&
         ball_bottom > paddle_top &&
         ball_top < paddle_bottom;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Simple axis-aligned bounding box collision detection
  int ball_left = ball.getX() - 5;   // Assuming ball radius of 5
  int ball_right = ball.getX() + 5;
  int ball_top = ball.getY() - 5;
  int ball_bottom = ball.getY() + 5;
  
  int brick_left = brick.getX() - 20;  // Assuming brick width of 40
  int brick_right = brick.getX() + 20;
  int brick_top = brick.getY() - 10;   // Assuming brick height of 20
  int brick_bottom = brick.getY() + 10;
  
  // Check if rectangles overlap
  return ball_right > brick_left &&
         ball_left < brick_right &&
         ball_bottom > brick_top &&
         ball_top < brick_bottom;
}

bool Collision::detectWallCollision(const Ball& ball) const {
  // Simple wall collision detection (assuming window size of 800x600)
  // Left and right walls
  if (ball.getX() <= 5 || ball.getX() >= 795) {
    return true;
  }
  // Top wall
  if (ball.getY() <= 5) {
    return true;
  }
  // Bottom wall - no collision here since ball would go out of bounds
  return false;
}