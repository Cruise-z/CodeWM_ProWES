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

// Constructor initializes the ball with default position and velocity
Ball::Ball() : x_(400), y_(300), dx_(2), dy_(2) {}

// Destructor
Ball::~Ball() = default;

// Move the ball based on its current velocity
std::string Ball::move() {
  x_ += dx_;
  y_ += dy_;
  return "Ball moved";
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

// Set the ball's velocity
void Ball::setVelocity(int dx, int dy) {
  dx_ = dx;
  dy_ = dy;
}

// Get the ball's current velocity in X direction
int Ball::getDX() const {
  return dx_;
}

// Get the ball's current velocity in Y direction
int Ball::getDY() const {
  return dy_;
}