/*
 * Copyright 2023 Your Name
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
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
      height_(20.0f),
      speed_(5.0f) {}

// Constructor with specified parameters
Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      speed_(speed) {}

// Getters
float Paddle::getX() const { return x_; }

float Paddle::getY() const { return y_; }

float Paddle::getWidth() const { return width_; }

float Paddle::getHeight() const { return height_; }

float Paddle::getSpeed() const { return speed_; }

// Setters
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= speed_;
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += speed_;
}

// Move the paddle up
void Paddle::moveUp() {
    y_ -= speed_;
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += speed_;
}