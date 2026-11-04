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
#include <cmath>

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  auto ball_pos = ball.getPosition();
  auto paddle_pos = paddle.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  // Assuming ball radius is 5 and paddle dimensions are 100x20
  const float ball_radius = 5.0f;
  const float paddle_width = paddle.getWidth();
  const float paddle_height = paddle.getHeight();
  
  // Check if ball is within paddle's horizontal bounds
  bool x_collision = (ball_pos.first + ball_radius >= paddle_pos.first) &&
                     (ball_pos.first - ball_radius <= paddle_pos.first + paddle_width);
  
  // Check if ball is within paddle's vertical bounds
  bool y_collision = (ball_pos.second + ball_radius >= paddle_pos.second) &&
                     (ball_pos.second - ball_radius <= paddle_pos.second + paddle_height);
  
  return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  // Assuming ball radius is 5 and brick dimensions are 50x20
  const float ball_radius = 5.0f;
  const float brick_width = 50.0f;
  const float brick_height = 20.0f;
  
  // Check if ball is within brick's horizontal bounds
  bool x_collision = (ball_pos.first + ball_radius >= brick_pos.first) &&
                     (ball_pos.first - ball_radius <= brick_pos.first + brick_width);
  
  // Check if ball is within brick's vertical bounds
  bool y_collision = (ball_pos.second + ball_radius >= brick_pos.second) &&
                     (ball_pos.second - ball_radius <= brick_pos.second + brick_height);
  
  return x_collision && y_collision;
}