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

// Default constructor
Paddle::Paddle()
    : x_(0.0f),
      y_(0.0f),
      width_(100.0f),
      height_(20.0f) {}

// Constructor with specified parameters
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x),
      y_(y),
      width_(width),
      height_(height) {}

// Getters
float Paddle::getX() const { return x_; }

float Paddle::getY() const { return y_; }

float Paddle::getWidth() const { return width_; }

float Paddle::getHeight() const { return height_; }

// Setters
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Move the paddle horizontally
void Paddle::move(float deltaX) {
    x_ += deltaX;
}

// Get the left edge of the paddle
float Paddle::getLeft() const {
    return x_;
}

// Get the right edge of the paddle
float Paddle::getRight() const {
    return x_ + width_;
}

// Get the top edge of the paddle
float Paddle::getTop() const {
    return y_;
}

// Get the bottom edge of the paddle
float Paddle::getBottom() const {
    return y_ + height_;
}