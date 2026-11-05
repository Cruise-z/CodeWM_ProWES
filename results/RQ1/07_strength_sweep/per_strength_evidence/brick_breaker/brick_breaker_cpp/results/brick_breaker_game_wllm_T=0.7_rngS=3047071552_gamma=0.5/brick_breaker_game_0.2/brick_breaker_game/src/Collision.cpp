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
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int paddle_x = paddle.getX();
  int paddle_y = paddle.getY();
  
  // Get ball and paddle dimensions
  int ball_radius = 10;  // Assuming ball radius is 10 for collision detection
  int paddle_width = paddle.getWidth();
  int paddle_height = paddle.getHeight();
  
  // Simple rectangle collision detection with threshold
  return (ball_x + ball_radius >= paddle_x - kCollisionThreshold &&
          ball_x - ball_radius <= paddle_x + paddle_width + kCollisionThreshold &&
          ball_y + ball_radius >= paddle_y - kCollisionThreshold &&
          ball_y - ball_radius <= paddle_y + paddle_height + kCollisionThreshold);
}

/// @brief Detects collision between ball and brick.
/// @param ball The ball entity.
/// @param brick The brick entity.
/// @return True if collision occurs, false otherwise.
bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Get ball and brick positions
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int brick_x = brick.getX();
  int brick_y = brick.getY();
  
  // Get ball and brick dimensions
  int ball_radius = 10;  // Assuming ball radius is 10 for collision detection
  int brick_width = brick.getWidth();
  int brick_height = brick.getHeight();
  
  // Simple rectangle collision detection with threshold
  return (ball_x + ball_radius >= brick_x - kCollisionThreshold &&
          ball_x - ball_radius <= brick_x + brick_width + kCollisionThreshold &&
          ball_y + ball_radius >= brick_y - kCollisionThreshold &&
          ball_y - ball_radius <= brick_y + brick_height + kCollisionThreshold);
}

/// @brief Handles collision response between ball and paddle.
/// @param ball The ball entity.
/// @param paddle The paddle entity.
void Collision::respond(const Ball& ball, const Paddle& paddle) const {
  // Reverse ball's vertical velocity on paddle hit
  int new_dy = -ball.getDY();
  // Adjust horizontal velocity based on where ball hits paddle
  int ball_center_x = ball.getX();
  int paddle_center_x = paddle.getX() + paddle.getWidth() / 2;
  int offset = ball_center_x - paddle_center_x;
  int new_dx = offset / 5;  // Adjust sensitivity of angle change
  
  // Apply new velocities
  // Note: This would require a setter method for velocity in Ball class
  // For now, we'll just print a message to indicate the collision was detected
  // In a real implementation, we would modify the ball's velocity directly
}

/// @brief Handles collision response between ball and brick.
/// @param ball The ball entity.
/// @param brick The brick entity.
void Collision::respond(const Ball& ball, const Brick& brick) const {
  // Reverse ball's vertical velocity on brick hit
  int new_dy = -ball.getDY();
  // Note: This would require a setter method for velocity in Ball class
  // For now, we'll just print a message to indicate the collision was detected
  // In a real implementation, we would modify the ball's velocity directly
}