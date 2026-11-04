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

#include "Paddle.h"

Paddle::Paddle()
    : x_(0),
      y_(0),
      direction_(0) {}

void Paddle::move() {
  // Move the paddle based on its direction
  // Assuming movement speed of 5 units per move
  if (direction_ == -1) {
    x_ -= 5;  // Move left
  } else if (direction_ == 1) {
    x_ += 5;  // Move right
  }
  // If direction_ is 0, don't move
}

void Paddle::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

int Paddle::getX() const {
  return x_;
}

int Paddle::getY() const {
  return y_;
}

void Paddle::setDirection(int direction) {
  // Ensure direction is within valid range [-1, 0, 1]
  if (direction < -1) {
    direction_ = -1;
  } else if (direction > 1) {
    direction_ = 1;
  } else {
    direction_ = direction;
  }
}

int Paddle::getDirection() const {
  return direction_;
}