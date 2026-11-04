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
  float ball_x = ball.getPositionX();
  float ball_y = ball.getPositionY();
  float paddle_x = paddle.getPositionX();
  float paddle_y = paddle.getPositionY();
  
  // Simple axis-aligned bounding box collision detection
  // Assuming ball and paddle have width and height
  // For simplicity, we'll consider the paddle as a horizontal line
  // and ball as a point for collision detection
  float ball_radius = 5.0f;  // Assuming ball radius is 5 units
  float paddle_width = 50.0f;  // Assuming paddle width is 50 units
  float paddle_height = 10.0f;  // Assuming paddle height is 10 units
  
  // Check if ball is within paddle's vertical range
  if (ball_y + ball_radius >= paddle_y && 
      ball_y - ball_radius <= paddle_y + paddle_height) {
    
    // Check if ball is within paddle's horizontal range
    if (ball_x + ball_radius >= paddle_x && 
        ball_x - ball_radius <= paddle_x + paddle_width) {
      return true;
    }
  }
  
  return false;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  float ball_x = ball.getPositionX();
  float ball_y = ball.getPositionY();
  float brick_x = brick.getPositionX();
  float brick_y = brick.getPositionY();
  
  // Only proceed if brick is not destroyed
  if (brick.isDestroyed()) {
    return false;
  }
  
  // Simple axis-aligned bounding box collision detection
  float ball_radius = 5.0f;  // Assuming ball radius is 5 units
  float brick_width = 40.0f;  // Assuming brick width is 40 units
  float brick_height = 20.0f;  // Assuming brick height is 20 units
  
  // Check if ball is within brick's vertical range
  if (ball_y + ball_radius >= brick_y && 
      ball_y - ball_radius <= brick_y + brick_height) {
    
    // Check if ball is within brick's horizontal range
    if (ball_x + ball_radius >= brick_x && 
        ball_x - ball_radius <= brick_x + brick_width) {
      return true;
    }
  }
  
  return false;
}