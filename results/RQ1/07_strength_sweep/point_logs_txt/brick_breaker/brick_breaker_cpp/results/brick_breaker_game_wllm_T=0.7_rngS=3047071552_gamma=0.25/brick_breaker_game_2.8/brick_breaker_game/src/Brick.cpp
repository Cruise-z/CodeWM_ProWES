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

// Default constructor - initialize brick properties
Brick::Brick()
    : x_(50.0f),       // Default x position
      y_(50.0f),       // Default y position
      width_(80.0f),   // Default width
      height_(30.0f),  // Default height
      destroyed_(false) {}  // Initially not destroyed

// Getters
float Brick::getX() const {
  return x_;
}

float Brick::getY() const {
  return y_;
}

float Brick::getWidth() const {
  return width_;
}

float Brick::getHeight() const {
  return height_;
}

bool Brick::isDestroyed() const {
  return destroyed_;
}

// Setters
void Brick::setPosition(float x, float y) {
  x_ = x;
  y_ = y;
}

void Brick::setSize(float width, float height) {
  width_ = width;
  height_ = height;
}

// Mark the brick as destroyed
void Brick::destroy() {
  destroyed_ = true;
}

// Reset the brick to initial state
void Brick::reset() {
  x_ = 50.0f;
  y_ = 50.0f;
  width_ = 80.0f;
  height_ = 30.0f;
  destroyed_ = false;
}