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

Paddle::Paddle()
    : x_(320.0f),
      y_(460.0f),
      width_(100.0f),
      height_(20.0f),
      speed_(5.0f) {}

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

void Paddle::moveLeft() {
  x_ -= speed_;
}

void Paddle::moveRight() {
  x_ += speed_;
}

void Paddle::reset() {
  // Reset to center position
  x_ = 320.0f;
  y_ = 460.0f;
}