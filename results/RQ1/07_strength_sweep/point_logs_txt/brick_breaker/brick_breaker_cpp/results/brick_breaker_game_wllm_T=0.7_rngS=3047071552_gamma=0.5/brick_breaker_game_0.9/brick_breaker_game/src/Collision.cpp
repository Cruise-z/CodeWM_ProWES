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

/// @brief Constructs a new Collision object.
Collision::Collision() = default;

/// @brief Destroys the Collision object.
Collision::~Collision() = default;

/// @brief Detects collision between ball and paddle.
/// @param ball The ball entity.
/// @param paddle The paddle entity.
/// @return True if collision is detected, false otherwise.
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  // Simple axis-aligned bounding box collision detection
  float ball_left = ball.getX() - 10.0f;   // Assuming ball radius is 10
  float ball_right = ball.getX() + 10.0f;
  float ball_top = ball.getY() - 10.0f;    // Assuming ball radius is 10
  float ball_bottom = ball.getY() + 10.0f;
  
  float paddle_left = paddle.getX() - 50.0f; // Assuming paddle width is 100
  float paddle_right = paddle.getX() + 50.0f;
  float paddle_top = paddle.getY() - 10.0f;  // Assuming paddle height is 20
  float paddle_bottom = paddle.getY() + 10.0f;

  // Check if rectangles overlap
  return ball_right > paddle_left &&
         ball_left < paddle_right &&
         ball_bottom > paddle_top &&
         ball_top < paddle_bottom;
}

/// @brief Detects collision between ball and brick.
/// @param ball The ball entity.
/// @param brick The brick entity.
/// @return True if collision is detected, false otherwise.
bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Skip collision check if brick is destroyed
  if (brick.isDestroyed()) {
    return false;
  }
  
  // Simple axis-aligned bounding box collision detection
  float ball_left = ball.getX() - 10.0f;   // Assuming ball radius is 10
  float ball_right = ball.getX() + 10.0f;
  float ball_top = ball.getY() - 10.0f;    // Assuming ball radius is 10
  float ball_bottom = ball.getY() + 10.0f;
  
  float brick_left = brick.getX() - 25.0f;  // Assuming brick width is 50
  float brick_right = brick.getX() + 25.0f;
  float brick_top = brick.getY() - 15.0f;   // Assuming brick height is 30
  float brick_bottom = brick.getY() + 15.0f;

  // Check if rectangles overlap
  return ball_right > brick_left &&
         ball_left < brick_right &&
         ball_bottom > brick_top &&
         ball_top < brick_bottom;
}