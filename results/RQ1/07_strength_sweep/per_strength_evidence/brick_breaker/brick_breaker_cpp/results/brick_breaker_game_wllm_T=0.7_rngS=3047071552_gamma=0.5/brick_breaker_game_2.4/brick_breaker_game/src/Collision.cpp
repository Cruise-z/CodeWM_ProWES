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

/**
 * @brief Constructs a new Collision object.
 */
Collision::Collision() {}

/**
 * @brief Detects collision between the ball and a brick.
 * 
 * @param ball The ball entity
 * @param entity The brick entity to check collision against
 * @return true if collision is detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& entity) const {
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int brick_x = entity.getPositionX();
  int brick_y = entity.getPositionY();
  
  // Calculate distance between ball and brick centers
  int dx = ball_x - brick_x;
  int dy = ball_y - brick_y;
  
  // Use squared distance to avoid expensive sqrt operation
  int distance_squared = dx * dx + dy * dy;
  
  // Compare with squared collision threshold
  int threshold_squared = kCollisionThreshold * kCollisionThreshold;
  
  return distance_squared <= threshold_squared;
}

/**
 * @brief Detects collision between the ball and the paddle.
 * 
 * @param ball The ball entity
 * @param paddle The paddle entity
 * @return true if collision is detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int paddle_x = paddle.getPositionX();
  
  // Simple horizontal collision detection with paddle
  // Assuming paddle is at fixed y position (e.g., near bottom of screen)
  // and ball is moving toward it
  int paddle_left = paddle_x - 25;  // Half of typical paddle width
  int paddle_right = paddle_x + 25;
  
  // Check if ball is within paddle x bounds
  if (ball_x >= paddle_left && ball_x <= paddle_right) {
    // Check if ball is close enough to paddle y position
    // Assuming paddle is at y=500 and ball is above it
    if (ball_y >= 490 && ball_y <= 510) {  // Adjust these values as needed
      return true;
    }
  }
  
  return false;
}