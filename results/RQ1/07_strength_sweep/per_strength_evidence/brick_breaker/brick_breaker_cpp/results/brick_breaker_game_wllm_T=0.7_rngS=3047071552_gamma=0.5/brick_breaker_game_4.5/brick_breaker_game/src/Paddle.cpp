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
    : x_pos_(0.0f),
      y_pos_(0.0f),
      width_(10.0f),
      height_(50.0f),
      speed_(5.0f) {}

void Paddle::move(float direction) {
  // Move the paddle vertically based on direction
  // Positive direction moves up, negative moves down
  y_pos_ += direction * speed_;
}

float Paddle::getPositionX() const {
  return x_pos_;
}

float Paddle::getPositionY() const {
  return y_pos_;
}

void Paddle::setPositionX(float x) {
  x_pos_ = x;
}

void Paddle::setPositionY(float y) {
  y_pos_ = y;
}

float Paddle::getWidth() const {
  return width_;
}

float Paddle::getHeight() const {
  return height_;
}