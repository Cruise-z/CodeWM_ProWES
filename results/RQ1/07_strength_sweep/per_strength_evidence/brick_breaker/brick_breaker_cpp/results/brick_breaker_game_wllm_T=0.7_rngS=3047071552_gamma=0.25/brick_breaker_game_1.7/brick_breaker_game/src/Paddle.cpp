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

// Constructor initializes the paddle with default position and dimensions
Paddle::Paddle() 
    : x_(350), 
      y_(550), 
      width_(100), 
      height_(20) {}

// Destructor
Paddle::~Paddle() = default;

// Move the paddle based on input
std::string Paddle::move() {
  // In a real implementation, this would respond to input
  // For now, we just return a status message
  return "Paddle moved";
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