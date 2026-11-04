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

// Default constructor initializes the paddle at the bottom center with default dimensions
Paddle::Paddle()
    : x_(350.0f),      // Default center X position (assuming screen width 800)
      y_(550.0f),      // Default bottom Y position (assuming screen height 600)
      width_(100.0f),  // Default width
      height_(20.0f),  // Default height
      speed_(5.0f)     // Default speed
{}

// Constructor with custom parameters
Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      speed_(speed)
{}

// Getters
float Paddle::getX() const {
    return x_;
}

float Paddle::getY() const {
    return y_;
}

float Paddle::getWidth() const {
    return width_;
}

float Paddle::getHeight() const {
    return height_;
}

float Paddle::getSpeed() const {
    return speed_;
}

// Setters
void Paddle::setX(float x) {
    x_ = x;
}

void Paddle::setY(float y) {
    y_ = y;
}

void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Move the paddle up
bool Paddle::moveUp() {
    // Move upward by speed amount
    y_ -= speed_;
    
    // Return success status (always true for this simple implementation)
    return true;
}

// Move the paddle down
bool Paddle::moveDown() {
    // Move downward by speed amount
    y_ += speed_;
    
    // Return success status (always true for this simple implementation)
    return true;
}

// Reset the paddle to its starting position
void Paddle::reset() {
    x_ = 350.0f;  // Center X
    y_ = 550.0f;  // Bottom Y
}