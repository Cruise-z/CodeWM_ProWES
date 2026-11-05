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
 * Calculates the distance between the ball and brick centers, and checks
 * if it's less than the collision threshold.
 * 
 * @param ball The ball entity
 * @param entity The brick entity
 * @return true if collision is detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& entity) const {
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int brick_x = entity.getPositionX();
  int brick_y = entity.getPositionY();
  
  // Calculate squared distances to avoid expensive sqrt operation
  int dx = ball_x - brick_x;
  int dy = ball_y - brick_y;
  int distance_squared = dx * dx + dy * dy;
  
  // Compare with threshold squared for efficiency
  int threshold_squared = kCollisionThreshold * kCollisionThreshold;
  
  return distance_squared < threshold_squared;
}

/**
 * @brief Detects collision between the ball and the paddle.
 * 
 * Calculates the distance between the ball and paddle centers, and checks
 * if it's less than the collision threshold.
 * 
 * @param ball The ball entity
 * @param paddle The paddle entity
 * @return true if collision is detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int paddle_x = paddle.getPositionX();
  int paddle_y = 50; // Assuming paddle Y position is fixed at 50 for simplicity
  
  // Calculate squared distances to avoid expensive sqrt operation
  int dx = ball_x - paddle_x;
  int dy = ball_y - paddle_y;
  int distance_squared = dx * dx + dy * dy;
  
  // Compare with threshold squared for efficiency
  int threshold_squared = kCollisionThreshold * kCollisionThreshold;
  
  return distance_squared < threshold_squared;
}