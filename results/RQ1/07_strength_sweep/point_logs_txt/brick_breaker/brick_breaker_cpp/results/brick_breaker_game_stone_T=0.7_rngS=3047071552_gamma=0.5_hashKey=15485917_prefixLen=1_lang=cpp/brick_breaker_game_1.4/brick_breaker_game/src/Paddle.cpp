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
  // Constructor initializes paddle at bottom center with default size
}

std::string Paddle::move(int direction) {
  // Move paddle left or right based on direction
  // Direction: -1 for left, 1 for right
  x_ += direction * 10;  // Move 10 pixels per move call
  
  // Constrain paddle within screen boundaries (assuming screen width is 800)
  if (x_ < 0) {
    x_ = 0;
  } else if (x_ > 700) {  // 800 - width_
    x_ = 700;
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