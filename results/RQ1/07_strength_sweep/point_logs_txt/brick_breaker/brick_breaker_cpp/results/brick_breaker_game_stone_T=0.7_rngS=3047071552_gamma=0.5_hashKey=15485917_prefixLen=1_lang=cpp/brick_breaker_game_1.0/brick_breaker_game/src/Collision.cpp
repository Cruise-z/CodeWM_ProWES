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
  // Get ball position and dimensions
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int ball_radius = 5; // Assuming ball radius is 5 for collision detection
  
  // Get paddle position and dimensions
  int paddle_x = paddle.getX();
  int paddle_y = paddle.getY();
  int paddle_width = paddle.getWidth();
  int paddle_height = paddle.getHeight();
  
  // Simple axis-aligned bounding box collision detection
  // Check if ball's x coordinate is within paddle's x range
  bool x_collision = (ball_x + ball_radius >= paddle_x) && 
                     (ball_x - ball_radius <= paddle_x + paddle_width);
  
  // Check if ball's y coordinate is within paddle's y range
  bool y_collision = (ball_y + ball_radius >= paddle_y) && 
                     (ball_y - ball_radius <= paddle_y + paddle_height);
  
  // Return true if both x and y collisions occur
  return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Get ball position and dimensions
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int ball_radius = 5; // Assuming ball radius is 5 for collision detection
  
  // Get brick position and dimensions
  int brick_x = brick.getX();
  int brick_y = brick.getY();
  int brick_width = brick.getWidth();
  int brick_height = brick.getHeight();
  
  // Simple axis-aligned bounding box collision detection
  // Check if ball's x coordinate is within brick's x range
  bool x_collision = (ball_x + ball_radius >= brick_x) && 
                     (ball_x - ball_radius <= brick_x + brick_width);
  
  // Check if ball's y coordinate is within brick's y range
  bool y_collision = (ball_y + ball_radius >= brick_y) && 
                     (ball_y - ball_radius <= brick_y + brick_height);
  
  // Return true if both x and y collisions occur
  return x_collision && y_collision;
}