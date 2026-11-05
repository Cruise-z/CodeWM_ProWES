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
    : x_(0.0f),
      y_(0.0f) {}

void Paddle::moveLeft() {
  // Move paddle left by 10 units
  x_ -= 10.0f;
}

void Paddle::moveRight() {
  // Move paddle right by 10 units
  x_ += 10.0f;
}

float Paddle::getX() const {
  return x_;
}

float Paddle::getY() const {
  return y_;
}

void Paddle::setPosition(float x, float y) {
  x_ = x;
  y_ = y;
}

float Paddle::getWidth() const {
  return kWidth;
}

float Paddle::getHeight() const {
  return kHeight;
}