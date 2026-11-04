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

Ball::Ball()
    : x_(400),    // Default center position
      y_(300),
      dx_(2),     // Default velocity
      dy_(2) {
  // Constructor initializes ball at center with default velocity
}

std::string Ball::move() {
  // Update position based on velocity
  x_ += dx_;
  y_ += dy_;
  
  // Return success status
  return "Ball moved successfully";
}

void Ball::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

int Ball::getX() const {
  return x_;
}

int Ball::getY() const {
  return y_;
}

void Ball::setVelocity(int dx, int dy) {
  dx_ = dx;
  dy_ = dy;
}

int Ball::getDX() const {
  return dx_;
}

int Ball::getDY() const {
  return dy_;
}