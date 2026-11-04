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

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Get ball properties
  float ball_x = ball.get_x();
  float ball_y = ball.get_y();
  float ball_radius = 5.0f; // Assuming ball radius is 5 units
  
  // Get brick properties
  float brick_x = brick.get_x();
  float brick_y = brick.get_y();
  float brick_width = brick.get_width();
  float brick_height = brick.get_height();
  
  // Check if brick is destroyed
  if (brick.is_destroyed()) {
    return false;
  }
  
  // Calculate the closest point on the brick to the ball
  float closest_x = std::max(brick_x, std::min(ball_x, brick_x + brick_width));
  float closest_y = std::max(brick_y, std::min(ball_y, brick_y + brick_height));
  
  // Calculate distance between ball center and closest point
  float distance_x = ball_x - closest_x;
  float distance_y = ball_y - closest_y;
  
  // Calculate squared distance to avoid sqrt computation
  float distance_squared = distance_x * distance_x + distance_y * distance_y;
  
  // Check if collision occurred (ball radius is 5)
  return distance_squared < (ball_radius * ball_radius);
}

// Helper function to check if a point is inside a rectangle
bool Collision::is_point_in_rect(float point_x, float point_y, float rect_x, float rect_y, 
                                float rect_width, float rect_height) const {
  return (point_x >= rect_x && point_x <= rect_x + rect_width &&
          point_y >= rect_y && point_y <= rect_y + rect_height);
}