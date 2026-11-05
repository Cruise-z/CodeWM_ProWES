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
  auto ball_pos = ball.getPosition();
  auto paddle_pos = paddle.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  // Assuming ball is circular with radius 5 and paddle is rectangular
  int ball_x = ball_pos.first;
  int ball_y = ball_pos.second;
  int paddle_x = paddle_pos.first;
  int paddle_y = paddle_pos.second;
  
  // Check if ball is within paddle's horizontal bounds
  bool x_collision = (ball_x >= paddle_x && ball_x <= paddle_x + paddle.kWidth);
  
  // Check if ball is within paddle's vertical bounds
  bool y_collision = (ball_y >= paddle_y && ball_y <= paddle_y + paddle.kHeight);
  
  return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  // Assuming ball is circular with radius 5 and brick is rectangular
  int ball_x = ball_pos.first;
  int ball_y = ball_pos.second;
  int brick_x = brick_pos.first;
  int brick_y = brick_pos.second;
  
  // Check if ball is within brick's horizontal bounds
  bool x_collision = (ball_x >= brick_x && ball_x <= brick_x + 50);
  
  // Check if ball is within brick's vertical bounds
  bool y_collision = (ball_y >= brick_y && ball_y <= brick_y + 20);
  
  return x_collision && y_collision;
}

bool Collision::detect(const Paddle& paddle, const Brick& brick) const {
  auto paddle_pos = paddle.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  int paddle_x = paddle_pos.first;
  int paddle_y = paddle_pos.second;
  int brick_x = brick_pos.first;
  int brick_y = brick_pos.second;
  
  // Check if paddle is within brick's horizontal bounds
  bool x_collision = (paddle_x >= brick_x && paddle_x <= brick_x + 50) ||
                     (paddle_x + paddle.kWidth >= brick_x && paddle_x + paddle.kWidth <= brick_x + 50);
  
  // Check if paddle is within brick's vertical bounds
  bool y_collision = (paddle_y >= brick_y && paddle_y <= brick_y + 20) ||
                     (paddle_y + paddle.kHeight >= brick_y && paddle_y + paddle.kHeight <= brick_y + 20);
  
  return x_collision && y_collision;
}