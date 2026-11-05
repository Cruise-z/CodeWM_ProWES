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

// Default constructor
Brick::Brick()
    : x_(0.0f),
      y_(0.0f),
      width_(50.0f),
      height_(20.0f),
      destroyed_(false) {}

// Constructor with specified parameters
Brick::Brick(float x, float y, float width, float height)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      destroyed_(false) {}

// Getters
float Brick::getX() const { return x_; }

float Brick::getY() const { return y_; }

float Brick::getWidth() const { return width_; }

float Brick::getHeight() const { return height_; }

bool Brick::isDestroyed() const { return destroyed_; }

// Setters
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Get the left edge of the brick
float Brick::getLeft() const {
    return x_;
}

// Get the right edge of the brick
float Brick::getRight() const {
    return x_ + width_;
}

// Get the top edge of the brick
float Brick::getTop() const {
    return y_;
}

// Get the bottom edge of the brick
float Brick::getBottom() const {
    return y_ + height_;
}