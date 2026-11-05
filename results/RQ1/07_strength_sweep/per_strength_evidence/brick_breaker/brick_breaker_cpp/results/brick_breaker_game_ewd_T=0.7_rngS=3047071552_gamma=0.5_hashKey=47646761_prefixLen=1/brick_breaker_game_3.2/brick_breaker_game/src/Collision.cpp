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
  // Get ball position and dimensions
  auto ball_pos = ball.getPosition();
  auto ball_vel = ball.getVelocity();
  
  // Get paddle position and dimensions
  auto paddle_pos = paddle.getPosition();
  float paddle_width = paddle.getWidth();
  float paddle_height = paddle.getHeight();
  
  // Calculate ball boundaries
  float ball_left = ball_pos.first - 5.0f;  // Assuming ball radius of 5
  float ball_right = ball_pos.first + 5.0f;
  float ball_top = ball_pos.second - 5.0f;  // Assuming ball radius of 5
  float ball_bottom = ball_pos.second + 5.0f;
  
  // Calculate paddle boundaries
  float paddle_left = paddle_pos.first;
  float paddle_right = paddle_pos.first + paddle_width;
  float paddle_top = paddle_pos.second;
  float paddle_bottom = paddle_pos.second + paddle_height;
  
  // Check for collision
  if (ball_right > paddle_left && 
      ball_left < paddle_right && 
      ball_bottom > paddle_top && 
      ball_top < paddle_bottom) {
    return true;
  }
  
  return false;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Get ball position and dimensions
  auto ball_pos = ball.getPosition();
  
  // Get brick position and dimensions
  auto brick_pos = brick.getPosition();
  float brick_width = brick.getWidth();
  float brick_height = brick.getHeight();
  
  // Calculate ball boundaries
  float ball_left = ball_pos.first - 5.0f;  // Assuming ball radius of 5
  float ball_right = ball_pos.first + 5.0f;
  float ball_top = ball_pos.second - 5.0f;  // Assuming ball radius of 5
  float ball_bottom = ball_pos.second + 5.0f;
  
  // Calculate brick boundaries
  float brick_left = brick_pos.first;
  float brick_right = brick_pos.first + brick_width;
  float brick_top = brick_pos.second;
  float brick_bottom = brick_pos.second + brick_height;
  
  // Check for collision
  if (ball_right > brick_left && 
      ball_left < brick_right && 
      ball_bottom > brick_top && 
      ball_top < brick_bottom) {
    return true;
  }
  
  return false;
}