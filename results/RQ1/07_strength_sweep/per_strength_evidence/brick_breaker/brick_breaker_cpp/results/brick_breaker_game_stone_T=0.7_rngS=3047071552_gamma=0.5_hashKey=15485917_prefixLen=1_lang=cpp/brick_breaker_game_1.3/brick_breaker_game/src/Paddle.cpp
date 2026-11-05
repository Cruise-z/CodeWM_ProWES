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
    : x_(350),      // Default center position
      y_(550),
      width_(100),
      height_(20) {
  // Constructor initializes paddle with default values
}

std::string Paddle::move(int direction) {
  // Move paddle based on direction (-1 for left, 1 for right)
  // Simple boundary checking to prevent going off-screen
  if (direction == -1 && x_ > 0) {
    x_ -= 10;  // Move left
  } else if (direction == 1 && x_ < 800 - width_) {
    x_ += 10;  // Move right
  }
  
  // Return success status
  return "Paddle moved successfully";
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

int Paddle::getWidth() const {
  return width_;
}

int Paddle::getHeight() const {
  return height_;
}