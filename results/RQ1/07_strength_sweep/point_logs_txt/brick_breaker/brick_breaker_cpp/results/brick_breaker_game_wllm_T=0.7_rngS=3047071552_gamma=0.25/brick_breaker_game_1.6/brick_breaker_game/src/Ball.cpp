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

#include "Ball.h"
#include <algorithm>

// Constructor initializes ball properties with default values
Ball::Ball()
    : x_(400),
      y_(300),
      velocity_x_(2),
      velocity_y_(2) {}

// Destructor
Ball::~Ball() = default;

// Move the ball according to its current velocity
std::string Ball::move() {
  // Update position based on velocity
  x_ += velocity_x_;
  y_ += velocity_y_;
  
  // Simple boundary collision handling (bouncing off walls)
  // Right wall
  if (x_ >= 790) {
    velocity_x_ = -velocity_x_;
    x_ = 790;
  }
  // Left wall
  if (x_ <= 0) {
    velocity_x_ = -velocity_x_;
    x_ = 0;
  }
  // Top wall
  if (y_ <= 0) {
    velocity_y_ = -velocity_y_;
    y_ = 0;
  }
  
  // Return success status
  return "Ball moved successfully";
}

// Set the ball's position
void Ball::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

// Get the ball's current X position
int Ball::getX() const {
  return x_;
}

// Get the ball's current Y position
int Ball::getY() const {
  return y_;
}