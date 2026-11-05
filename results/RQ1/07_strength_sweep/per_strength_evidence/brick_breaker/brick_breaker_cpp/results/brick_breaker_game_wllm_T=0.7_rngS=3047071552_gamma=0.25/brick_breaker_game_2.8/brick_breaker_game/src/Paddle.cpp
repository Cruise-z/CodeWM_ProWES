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

// Default constructor - initialize paddle properties
Paddle::Paddle()
    : x_(350.0f),      // Center of screen horizontally
      y_(550.0f),      // Near bottom of screen
      width_(100.0f),  // Paddle width
      height_(20.0f),  // Paddle height
      speed_(5.0f) {}   // Movement speed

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

// Setters
void Paddle::setPosition(float x, float y) {
  x_ = x;
  y_ = y;
}

void Paddle::setSize(float width, float height) {
  width_ = width;
  height_ = height;
}

void Paddle::setSpeed(float speed) {
  speed_ = speed;
}

// Move the paddle left
void Paddle::moveLeft() {
  x_ -= speed_;
}

// Move the paddle right
void Paddle::moveRight() {
  x_ += speed_;
}

// Reset the paddle to initial position
void Paddle::reset() {
  x_ = 350.0f;
  y_ = 550.0f;
}