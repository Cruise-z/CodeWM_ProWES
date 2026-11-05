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

#include "Ball.h"

// Default constructor initializes the ball at the center with zero velocity
Ball::Ball()
    : x_(400.0f),   // Default center X position
      y_(300.0f),   // Default center Y position
      dx_(0.0f),    // Default zero X velocity
      dy_(0.0f),    // Default zero Y velocity
      speed_(2.0f)  // Default speed
{}

// Constructor with custom parameters
Ball::Ball(float x, float y, float dx, float dy, float speed)
    : x_(x),
      y_(y),
      dx_(dx),
      dy_(dy),
      speed_(speed)
{}

// Getters
float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getDX() const {
    return dx_;
}

float Ball::getDY() const {
    return dy_;
}

// Setters
void Ball::setX(float x) {
    x_ = x;
}

void Ball::setY(float y) {
    y_ = y;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Move the ball according to its velocity
bool Ball::move() {
    // Update position based on velocity
    x_ += dx_;
    y_ += dy_;
    
    // Return success status (always true for this simple implementation)
    return true;
}

// Reverse the X velocity of the ball
void Ball::reverseDX() {
    dx_ = -dx_;
}

// Reverse the Y velocity of the ball
void Ball::reverseDY() {
    dy_ = -dy_;
}

// Reset the ball to its starting position
void Ball::reset() {
    x_ = 400.0f;  // Center X
    y_ = 300.0f;  // Center Y
    dx_ = 2.0f;   // Positive X velocity
    dy_ = -2.0f;  // Negative Y velocity (upward)
}