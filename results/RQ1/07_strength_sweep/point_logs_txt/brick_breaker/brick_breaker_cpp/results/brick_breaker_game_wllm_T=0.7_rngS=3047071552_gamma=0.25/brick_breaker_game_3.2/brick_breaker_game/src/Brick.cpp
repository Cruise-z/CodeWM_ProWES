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

#include "Brick.h"

// Default constructor initializes the brick at default position with intact state
Brick::Brick(float x, float y)
    : x_(x),
      y_(y),
      width_(50.0f),
      height_(20.0f),
      destroyed_(false) {}

// Destructor
Brick::~Brick() = default;

// Check if the brick is destroyed
bool Brick::is_destroyed() const {
  return destroyed_;
}

// Destroy the brick
std::string Brick::destroy() {
  if (!destroyed_) {
    destroyed_ = true;
    return "Brick destroyed";
  }
  return "Brick already destroyed";
}

// Get the current x position of the brick
float Brick::get_x() const {
  return x_;
}

// Get the current y position of the brick
float Brick::get_y() const {
  return y_;
}

// Get the width of the brick
float Brick::get_width() const {
  return width_;
}

// Get the height of the brick
float Brick::get_height() const {
  return height_;
}