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
#include <algorithm>

// Constructor initializes paddle properties with default values
Paddle::Paddle()
    : x_(350),
      y_(550),
      width_(100),
      height_(20) {}

// Destructor
Paddle::~Paddle() = default;

// Move the paddle left
std::string Paddle::moveLeft() {
  // Move left by 10 pixels, but ensure it doesn't go beyond the left edge
  x_ = std::max(0, x_ - 10);
  
  // Return success status
  return "Paddle moved left successfully";
}

// Move the paddle right
std::string Paddle::moveRight() {
  // Move right by 10 pixels, but ensure it doesn't go beyond the right edge
  // Assuming screen width is 800 pixels, paddle width is 100 pixels
  x_ = std::min(700, x_ + 10);
  
  // Return success status
  return "Paddle moved right successfully";
}

// Set the paddle's position
void Paddle::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

// Get the paddle's current X position
int Paddle::getX() const {
  return x_;
}

// Get the paddle's current Y position
int Paddle::getY() const {
  return y_;
}

// Get the paddle's width
int Paddle::getWidth() const {
  return width_;
}

// Get the paddle's height
int Paddle::getHeight() const {
  return height_;
}