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
/// @brief Implementation of the Collision detection and response rules.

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
  float ball_x = ball.getX();
  float ball_y = ball.getY();
  float paddle_x = paddle.getX();
  float paddle_y = paddle.getY();
  
  // Check if ball is within paddle's horizontal bounds
  bool horizontally_collided = (ball_x >= paddle_x && 
                                ball_x <= paddle_x + kPaddleWidth);
  
  // Check if ball is within paddle's vertical bounds
  bool vertically_collided = (ball_y >= paddle_y && 
                              ball_y <= paddle_y + kPaddleHeight);
  
  // Return true if both conditions are met
  return horizontally_collided && vertically_collided;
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
  float ball_x = ball.getX();
  float ball_y = ball.getY();
  float brick_x = brick.getX();
  float brick_y = brick.getY();
  
  // Check if ball is within brick's horizontal bounds
  bool horizontally_collided = (ball_x >= brick_x && 
                                ball_x <= brick_x + kBrickWidth);
  
  // Check if ball is within brick's vertical bounds
  bool vertically_collided = (ball_y >= brick_y && 
                              ball_y <= brick_y + kBrickHeight);
  
  // Return true if both conditions are met
  return horizontally_collided && vertically_collided;
}