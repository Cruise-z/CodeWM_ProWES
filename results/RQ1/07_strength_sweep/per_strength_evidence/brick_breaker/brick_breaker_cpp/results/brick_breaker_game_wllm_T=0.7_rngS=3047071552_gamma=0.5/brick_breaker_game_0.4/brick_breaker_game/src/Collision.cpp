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
/// @brief Implementation of the Collision domain rule.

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
  // Get ball and paddle positions
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int paddle_x = paddle.getX();
  int paddle_y = paddle.getY();
  
  // Calculate boundaries for collision detection
  int ball_left = ball_x - kBallRadius;
  int ball_right = ball_x + kBallRadius;
  int ball_top = ball_y - kBallRadius;
  int ball_bottom = ball_y + kBallRadius;
  
  int paddle_left = paddle_x;
  int paddle_right = paddle_x + kPaddleWidth;
  int paddle_top = paddle_y;
  int paddle_bottom = paddle_y + kPaddleHeight;
  
  // Check if rectangles overlap
  return (ball_right >= paddle_left && 
          ball_left <= paddle_right &&
          ball_bottom >= paddle_top &&
          ball_top <= paddle_bottom);
}

/// @brief Detects collision between ball and brick.
/// @param ball The ball entity.
/// @param brick The brick entity.
/// @return True if collision occurs, false otherwise.
bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Skip collision check if brick is destroyed
  if (brick.isDestroyed()) {
    return false;
  }
  
  // Get ball and brick positions
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int brick_x = brick.getX();
  int brick_y = brick.getY();
  
  // Calculate boundaries for collision detection
  int ball_left = ball_x - kBallRadius;
  int ball_right = ball_x + kBallRadius;
  int ball_top = ball_y - kBallRadius;
  int ball_bottom = ball_y + kBallRadius;
  
  int brick_left = brick_x;
  int brick_right = brick_x + kBrickWidth;
  int brick_top = brick_y;
  int brick_bottom = brick_y + kBrickHeight;
  
  // Check if rectangles overlap
  return (ball_right >= brick_left && 
          ball_left <= brick_right &&
          ball_bottom >= brick_top &&
          ball_top <= brick_bottom);
}