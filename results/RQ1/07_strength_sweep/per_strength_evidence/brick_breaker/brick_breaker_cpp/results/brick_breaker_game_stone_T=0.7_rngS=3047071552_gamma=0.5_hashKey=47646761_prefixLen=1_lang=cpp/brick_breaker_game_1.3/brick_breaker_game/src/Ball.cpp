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
    : x_(100),
      y_(100),
      dx_(2),
      dy_(2) {
  // Initialize ball at position (100, 100) with velocity (2, 2)
}

void Ball::move() {
  // Update ball position based on velocity
  x_ += dx_;
  y_ += dy_;
}

int Ball::getPositionX() const {
  return x_;
}

int Ball::getPositionY() const {
  return y_;
}

void Ball::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}