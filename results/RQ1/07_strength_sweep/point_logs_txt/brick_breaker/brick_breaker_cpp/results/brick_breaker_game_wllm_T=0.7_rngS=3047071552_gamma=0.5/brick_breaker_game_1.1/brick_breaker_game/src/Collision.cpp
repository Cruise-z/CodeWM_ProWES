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

/// @brief Constructs a new Collision object.
Collision::Collision() = default;

/// @brief Destroys the Collision object.
Collision::~Collision() = default;

/// @brief Detects collision between ball and paddle.
/// @param ball The ball entity.
/// @param paddle The paddle entity.
/// @return True if collision occurs, false otherwise.
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  // Simple axis-aligned bounding box collision detection
  float ball_right = ball.getX() + 10.0f;  // Assuming ball radius is 10
  float ball_bottom = ball.getY() + 10.0f; // Assuming ball radius is 10
  float paddle_right = paddle.getX() + paddle.getWidth();
  float paddle_bottom = paddle.getY() + paddle.getHeight();
  
  return ball.getX() < paddle_right &&
         ball_right > paddle.getX() &&
         ball.getY() < paddle_bottom &&
         ball_bottom > paddle.getY();
}

/// @brief Detects collision between ball and brick.
/// @param ball The ball entity.
/// @param brick The brick entity.
/// @return True if collision occurs, false otherwise.
bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Simple axis-aligned bounding box collision detection
  float ball_right = ball.getX() + 10.0f;  // Assuming ball radius is 10
  float ball_bottom = ball.getY() + 10.0f; // Assuming ball radius is 10
  float brick_right = brick.getX() + brick.getWidth();
  float brick_bottom = brick.getY() + brick.getHeight();
  
  return ball.getX() < brick_right &&
         ball_right > brick.getX() &&
         ball.getY() < brick_bottom &&
         ball_bottom > brick.getY();
}