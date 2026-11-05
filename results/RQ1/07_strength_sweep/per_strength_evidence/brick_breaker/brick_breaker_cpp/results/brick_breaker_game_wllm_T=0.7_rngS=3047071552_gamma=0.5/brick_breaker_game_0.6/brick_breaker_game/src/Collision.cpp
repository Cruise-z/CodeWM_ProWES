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

/// @file src/Collision.cpp
/// @brief Implementation of the Collision rule class.

#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include <cmath>

/// @brief Default constructor for Collision.
Collision::Collision() {}

/// @brief Default destructor for Collision.
Collision::~Collision() {}

/// @brief Detects collision between ball and paddle.
/// @param ball The ball entity.
/// @param paddle The paddle entity.
/// @return True if collision occurs, false otherwise.
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
  // Get ball and paddle positions and dimensions
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int paddle_x = paddle.getX();
  int paddle_y = paddle.getY();
  int paddle_width = paddle.getWidth();
  int paddle_height = paddle.getHeight();
  
  // Simple axis-aligned bounding box collision detection
  // Check if ball's x-coordinate is within paddle's x-range
  bool x_collision = (ball_x >= paddle_x && ball_x <= paddle_x + paddle_width);
  
  // Check if ball's y-coordinate is within paddle's y-range
  bool y_collision = (ball_y >= paddle_y && ball_y <= paddle_y + paddle_height);
  
  // Collision occurs if both x and y ranges overlap
  return x_collision && y_collision;
}

/// @brief Detects collision between ball and brick.
/// @param ball The ball entity.
/// @param brick The brick entity.
/// @return True if collision occurs, false otherwise.
bool Collision::detect(const Ball& ball, const Brick& brick) {
  // Get ball and brick positions and dimensions
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int brick_x = brick.getX();
  int brick_y = brick.getY();
  int brick_width = brick.getWidth();
  int brick_height = brick.getHeight();
  
  // Simple axis-aligned bounding box collision detection
  // Check if ball's x-coordinate is within brick's x-range
  bool x_collision = (ball_x >= brick_x && ball_x <= brick_x + brick_width);
  
  // Check if ball's y-coordinate is within brick's y-range
  bool y_collision = (ball_y >= brick_y && ball_y <= brick_y + brick_height);
  
  // Collision occurs if both x and y ranges overlap
  return x_collision && y_collision;
}