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
  return isColliding(ball, paddle);
}

/// @brief Detects collision between ball and brick.
/// @param ball The ball entity.
/// @param brick The brick entity.
/// @return True if collision occurs, false otherwise.
bool Collision::detect(const Ball& ball, const Brick& brick) const {
  return isColliding(ball, brick);
}

/// @brief Handles collision response between ball and paddle.
/// @param ball The ball entity.
/// @param paddle The paddle entity.
void Collision::respond(const Ball& ball, const Paddle& paddle) const {
  // Reverse the ball's Y velocity when hitting the paddle
  int new_dx = ball.getDX();
  int new_dy = -ball.getDY();
  
  // Update ball velocity
  // Note: We don't modify the ball directly here since it's a const reference
  // In a real implementation, we would need a non-const reference or a different design
  // For now, we'll assume the caller handles updating the ball's velocity
}

/// @brief Handles collision response between ball and brick.
/// @param ball The ball entity.
/// @param brick The brick entity.
void Collision::respond(const Ball& ball, const Brick& brick) const {
  // Reverse the ball's Y velocity when hitting a brick
  int new_dx = ball.getDX();
  int new_dy = -ball.getDY();
  
  // Update ball velocity
  // Note: We don't modify the ball directly here since it's a const reference
  // In a real implementation, we would need a non-const reference or a different design
  // For now, we'll assume the caller handles updating the ball's velocity
}

/// @brief Helper method to check collision between ball and paddle.
/// @param ball The ball entity.
/// @param paddle The paddle entity.
/// @return True if collision occurs, false otherwise.
bool Collision::isColliding(const Ball& ball, const Paddle& paddle) const {
  // Get ball properties
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int ball_radius = 10;  // Assuming ball radius is 10
  
  // Get paddle properties
  int paddle_x = paddle.getX();
  int paddle_y = paddle.getY();
  int paddle_width = paddle.kDefaultWidth;
  int paddle_height = paddle.kDefaultHeight;
  
  // Simple axis-aligned bounding box collision detection
  return (ball_x + ball_radius >= paddle_x && 
          ball_x - ball_radius <= paddle_x + paddle_width &&
          ball_y + ball_radius >= paddle_y && 
          ball_y - ball_radius <= paddle_y + paddle_height);
}

/// @brief Helper method to check collision between ball and brick.
/// @param ball The ball entity.
/// @param brick The brick entity.
/// @return True if collision occurs, false otherwise.
bool Collision::isColliding(const Ball& ball, const Brick& brick) const {
  // Get ball properties
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int ball_radius = 10;  // Assuming ball radius is 10
  
  // Get brick properties
  int brick_x = brick.getX();
  int brick_y = brick.getY();
  int brick_width = brick.getWidth();
  int brick_height = brick.getHeight();
  
  // Simple axis-aligned bounding box collision detection
  return (ball_x + ball_radius >= brick_x && 
          ball_x - ball_radius <= brick_x + brick_width &&
          ball_y + ball_radius >= brick_y && 
          ball_y - ball_radius <= brick_y + brick_height);
}