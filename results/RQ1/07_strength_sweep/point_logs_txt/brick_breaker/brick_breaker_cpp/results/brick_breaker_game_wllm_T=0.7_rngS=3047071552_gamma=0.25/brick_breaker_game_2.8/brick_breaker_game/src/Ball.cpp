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

// Default constructor - initialize ball properties
Ball::Ball()
    : x_(400.0f),       // Center of screen
      y_(300.0f),       // Center of screen
      dx_(2.0f),        // Horizontal velocity
      dy_(2.0f),        // Vertical velocity
      radius_(10.0f) {}  // Ball radius

// Getters
float Ball::getX() const {
  return x_;
}

float Ball::getY() const {
  return y_;
}

float Ball::getRadius() const {
  return radius_;
}

// Setters
void Ball::setPosition(float x, float y) {
  x_ = x;
  y_ = y;
}

void Ball::setVelocity(float dx, float dy) {
  dx_ = dx;
  dy_ = dy;
}

// Move the ball based on its current velocity
void Ball::move() {
  x_ += dx_;
  y_ += dy_;
}

// Reverse the ball's vertical velocity (bounce off top/bottom walls)
void Ball::bounceY() {
  dy_ = -dy_;
}

// Reverse the ball's horizontal velocity (bounce off sides)
void Ball::bounceX() {
  dx_ = -dx_;
}

// Reset the ball to initial position and velocity
void Ball::reset() {
  x_ = 400.0f;
  y_ = 300.0f;
  dx_ = 2.0f;
  dy_ = 2.0f;
}