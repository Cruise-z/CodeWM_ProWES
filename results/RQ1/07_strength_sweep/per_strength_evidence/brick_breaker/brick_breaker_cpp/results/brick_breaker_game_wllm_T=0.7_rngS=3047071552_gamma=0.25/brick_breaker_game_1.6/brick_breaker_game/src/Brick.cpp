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

// Constructor initializes brick properties with default values
Brick::Brick(int x, int y, int width, int height)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      destroyed_(false) {}

// Destructor
Brick::~Brick() = default;

// Destroy the brick
std::string Brick::destroy() {
  destroyed_ = true;
  
  // Return success status
  return "Brick destroyed successfully";
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
  return destroyed_;
}

// Set the brick's position
void Brick::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

// Get the brick's current X position
int Brick::getX() const {
  return x_;
}

// Get the brick's current Y position
int Brick::getY() const {
  return y_;
}

// Get the brick's width
int Brick::getWidth() const {
  return width_;
}

// Get the brick's height
int Brick::getHeight() const {
  return height_;
}