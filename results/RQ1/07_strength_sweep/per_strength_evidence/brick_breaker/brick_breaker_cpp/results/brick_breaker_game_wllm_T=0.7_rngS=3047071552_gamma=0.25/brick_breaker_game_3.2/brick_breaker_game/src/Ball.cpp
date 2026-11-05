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
#include <cmath>

// Default constructor initializes the ball at center with zero velocity
Ball::Ball()
    : x_(0.0f),
      y_(0.0f),
      velocity_x_(0.0f),
      velocity_y_(0.0f) {}

// Destructor
Ball::~Ball() = default;

// Move the ball according to its current velocity
std::string Ball::move() {
  x_ += velocity_x_;
  y_ += velocity_y_;
  return "Ball moved";
}

// Get the current x position of the ball
float Ball::get_x() const {
  return x_;
}

// Get the current y position of the ball
float Ball::get_y() const {
  return y_;
}

// Get the current x velocity of the ball
float Ball::get_velocity_x() const {
  return velocity_x_;
}

// Get the current y velocity of the ball
float Ball::get_velocity_y() const {
  return velocity_y_;
}

// Set the ball's position
void Ball::set_position(float x, float y) {
  x_ = x;
  y_ = y;
}

// Set the ball's velocity
void Ball::set_velocity(float vx, float vy) {
  velocity_x_ = vx;
  velocity_y_ = vy;
}

// Reverse the ball's horizontal velocity (bounce off walls)
void Ball::reverse_horizontal_velocity() {
  velocity_x_ = -velocity_x_;
}

// Reverse the ball's vertical velocity (bounce off walls/paddle)
void Ball::reverse_vertical_velocity() {
  velocity_y_ = -velocity_y_;
}