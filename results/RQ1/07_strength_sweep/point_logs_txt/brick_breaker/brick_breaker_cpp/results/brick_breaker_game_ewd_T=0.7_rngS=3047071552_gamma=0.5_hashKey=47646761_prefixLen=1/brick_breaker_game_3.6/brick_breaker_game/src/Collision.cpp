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
  auto ball_pos = ball.getPosition();
  auto paddle_pos = paddle.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  // Assuming ball is represented as a point and paddle as a rectangle
  float ball_x = ball_pos.first;
  float ball_y = ball_pos.second;
  float paddle_x = paddle_pos.first;
  float paddle_y = paddle_pos.second;
  float paddle_width = paddle.getWidth();
  float paddle_height = paddle.getHeight();
  
  // Check if ball is within paddle's horizontal bounds
  bool x_collision = (ball_x >= paddle_x && ball_x <= paddle_x + paddle_width);
  
  // Check if ball is within paddle's vertical bounds
  bool y_collision = (ball_y >= paddle_y && ball_y <= paddle_y + paddle_height);
  
  return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  // Assuming ball is represented as a point and brick as a rectangle
  float ball_x = ball_pos.first;
  float ball_y = ball_pos.second;
  float brick_x = brick_pos.first;
  float brick_y = brick_pos.second;
  
  // For simplicity, assume brick has fixed dimensions
  // In a more complex implementation, these could be member variables of Brick
  const float BRICK_WIDTH = 50.0f;
  const float BRICK_HEIGHT = 20.0f;
  
  // Check if ball is within brick's horizontal bounds
  bool x_collision = (ball_x >= brick_x && ball_x <= brick_x + BRICK_WIDTH);
  
  // Check if ball is within brick's vertical bounds
  bool y_collision = (ball_y >= brick_y && ball_y <= brick_y + BRICK_HEIGHT);
  
  return x_collision && y_collision;
}