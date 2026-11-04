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

// Default constructor initializes the brick at a specified position with default dimensions
// and sets it as not destroyed
Brick::Brick()
    : x_(50.0f),      // Default X position
      y_(50.0f),      // Default Y position
      width_(80.0f),  // Default width
      height_(20.0f), // Default height
      destroyed_(false) // Default not destroyed
{}

// Constructor with custom parameters
Brick::Brick(float x, float y, float width, float height)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      destroyed_(false)
{}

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

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Setters
void Brick::setX(float x) {
    x_ = x;
}

void Brick::setY(float y) {
    y_ = y;
}

void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Reset the brick to its initial state
void Brick::reset() {
    destroyed_ = false;
}