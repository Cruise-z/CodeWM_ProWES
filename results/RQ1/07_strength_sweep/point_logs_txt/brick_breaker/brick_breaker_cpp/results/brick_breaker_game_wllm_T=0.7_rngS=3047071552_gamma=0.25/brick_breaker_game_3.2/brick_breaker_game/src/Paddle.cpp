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

// Default constructor initializes the paddle at default position
Paddle::Paddle()
    : x_(0.0f),
      y_(0.0f),
      width_(10.0f),
      height_(50.0f),
      speed_(5.0f) {}

// Destructor
Paddle::~Paddle() = default;

// Move the paddle left
std::string Paddle::move_left() {
  x_ -= speed_;
  return "Paddle moved left";
}

// Move the paddle right
std::string Paddle::move_right() {
  x_ += speed_;
  return "Paddle moved right";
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