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
/// @brief Implementation of the Collision rule engine.

#include "Collision.h"
#include <cmath>

/// @brief Constructs a new Collision object.
Collision::Collision() = default;

/// @brief Destroys the Collision object.
Collision::~Collision() = default;

/// @brief Detects collision between ball and paddle.
/// @param ball The ball entity.
/// @param paddle The paddle entity.
/// @return True if collision is detected, false otherwise.
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  // Calculate distance between ball and paddle centers
  float ball_x = ball.getX();
  float ball_y = ball.getY();
  float paddle_x = paddle.getX();
  float paddle_y = paddle.getY();
  
  // Simple rectangular collision detection
  // Assuming ball radius is 5 and paddle dimensions are 80x10
  float ball_radius = 5.0f;
  float paddle_width = 80.0f;
  float paddle_height = 10.0f;
  
  // Check if ball's center is within paddle's boundaries
  if (ball_x + ball_radius > paddle_x && 
      ball_x - ball_radius < paddle_x + paddle_width &&
      ball_y + ball_radius > paddle_y && 
      ball_y - ball_radius < paddle_y + paddle_height) {
    return true;
  }
  
  return false;
}

/// @brief Detects collision between ball and brick.
/// @param ball The ball entity.
/// @param brick The brick entity.
/// @return True if collision is detected, false otherwise.
bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Skip collision check if brick is already destroyed
  if (brick.isDestroyed()) {
    return false;
  }
  
  // Calculate distance between ball and brick centers
  float ball_x = ball.getX();
  float ball_y = ball.getY();
  float brick_x = brick.getX();
  float brick_y = brick.getY();
  
  // Simple rectangular collision detection
  // Assuming ball radius is 5 and brick dimensions are 60x20
  float ball_radius = 5.0f;
  float brick_width = 60.0f;
  float brick_height = 20.0f;
  
  // Check if ball's center is within brick's boundaries
  if (ball_x + ball_radius > brick_x && 
      ball_x - ball_radius < brick_x + brick_width &&
      ball_y + ball_radius > brick_y && 
      ball_y - ball_radius < brick_y + brick_height) {
    return true;
  }
  
  return false;
}