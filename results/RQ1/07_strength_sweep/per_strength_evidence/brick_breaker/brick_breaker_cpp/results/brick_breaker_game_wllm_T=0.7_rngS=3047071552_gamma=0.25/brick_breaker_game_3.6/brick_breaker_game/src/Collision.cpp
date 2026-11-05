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
#include "Ball.h"
#include "Brick.h"

/**
 * @brief Construct a new Collision object.
 */
Collision::Collision() = default;

/**
 * @brief Destroy the Collision object.
 */
Collision::~Collision() = default;

/**
 * @brief Detect collision between the ball and a brick.
 * 
 * @param ball The ball object to check collision with
 * @param brick The brick object to check collision with
 * @return true If a collision is detected
 * @return false If no collision is detected
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Get ball and brick positions and dimensions
  float ball_x = ball.get_x();
  float ball_y = ball.get_y();
  float ball_radius = 5.0f; // Assuming ball radius is 5 units
  
  float brick_x = brick.get_x();
  float brick_y = brick.get_y();
  float brick_width = brick.get_width();
  float brick_height = brick.get_height();
  
  // Check if brick is destroyed
  if (brick.is_destroyed()) {
    return false;
  }
  
  // Simple axis-aligned bounding box collision detection
  // Calculate the closest point on the brick to the ball
  float closest_x = clamp(ball_x, brick_x, brick_x + brick_width);
  float closest_y = clamp(ball_y, brick_y, brick_y + brick_height);
  
  // Calculate distance between ball center and closest point
  float distance_x = ball_x - closest_x;
  float distance_y = ball_y - closest_y;
  
  // Calculate the squared distance (avoid sqrt for performance)
  float distance_squared = (distance_x * distance_x) + (distance_y * distance_y);
  
  // Compare with squared radius to determine collision
  return distance_squared <= (ball_radius * ball_radius);
}

/**
 * @brief Clamp a value between min and max
 * 
 * @param value The value to clamp
 * @param min The minimum value
 * @param max The maximum value
 * @return float The clamped value
 */
float Collision::clamp(float value, float min, float max) const {
  if (value < min) {
    return min;
  }
  if (value > max) {
    return max;
  }
  return value;
}