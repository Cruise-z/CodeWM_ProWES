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

// Constructor implementation
Paddle::Paddle()
    : x_(200.0f),       // Default x position
      y_(400.0f),       // Default y position
      width_(80.0f),    // Default width
      height_(10.0f),   // Default height
      speed_(5.0f) {}   // Default movement speed

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle left
std::string Paddle::move_left() {
  // Move paddle left by its speed
  x_ -= speed_;
  
  // Ensure paddle doesn't move outside the left boundary (assume screen width is 600)
  x_ = std::max(x_, 0.0f);
  
  return "Paddle moved left successfully";
}

// Move the paddle right
std::string Paddle::move_right() {
  // Move paddle right by its speed
  x_ += speed_;
  
  // Ensure paddle doesn't move outside the right boundary (assume screen width is 600)
  // Paddle width is 80, so right boundary is 600 - 80 = 520
  x_ = std::min(x_, 520.0f);
  
  return "Paddle moved right successfully";
}

// Get the current x position of the paddle
float Paddle::get_x() const {
  return x_;
}

// Get the current y position of the paddle
float Paddle::get_y() const {
  return y_;
}

// Get the width of the paddle
float Paddle::get_width() const {
  return width_;
}

// Get the height of the paddle
float Paddle::get_height() const {
  return height_;
}

// Set the paddle's position
void Paddle::set_position(float x, float y) {
  x_ = x;
  y_ = y;
}