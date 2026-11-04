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
#include <cmath>

Collision::Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  auto ball_pos = ball.getPosition();
  auto paddle_pos = paddle.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  float ball_left = ball_pos.first - 10.0f;  // Assuming ball width is 20
  float ball_right = ball_pos.first + 10.0f;
  float ball_top = ball_pos.second - 10.0f;  // Assuming ball height is 20
  float ball_bottom = ball_pos.second + 10.0f;
  
  float paddle_left = paddle_pos.first - 50.0f;  // Assuming paddle width is 100
  float paddle_right = paddle_pos.first + 50.0f;
  float paddle_top = paddle_pos.second - 10.0f;  // Assuming paddle height is 20
  float paddle_bottom = paddle_pos.second + 10.0f;
  
  // Check if rectangles overlap
  return (ball_right > paddle_left && 
          ball_left < paddle_right && 
          ball_bottom > paddle_top && 
          ball_top < paddle_bottom);
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Only proceed if brick is not destroyed
  if (brick.isDestroyed()) {
    return false;
  }
  
  // Simple axis-aligned bounding box collision detection
  float ball_left = ball_pos.first - 10.0f;  // Assuming ball width is 20
  float ball_right = ball_pos.first + 10.0f;
  float ball_top = ball_pos.second - 10.0f;  // Assuming ball height is 20
  float ball_bottom = ball_pos.second + 10.0f;
  
  float brick_left = brick_pos.first - 25.0f;  // Assuming brick width is 50
  float brick_right = brick_pos.first + 25.0f;
  float brick_top = brick_pos.second - 10.0f;  // Assuming brick height is 20
  float brick_bottom = brick_pos.second + 10.0f;
  
  // Check if rectangles overlap
  return (ball_right > brick_left && 
          ball_left < brick_right && 
          ball_bottom > brick_top && 
          ball_top < brick_bottom);
}