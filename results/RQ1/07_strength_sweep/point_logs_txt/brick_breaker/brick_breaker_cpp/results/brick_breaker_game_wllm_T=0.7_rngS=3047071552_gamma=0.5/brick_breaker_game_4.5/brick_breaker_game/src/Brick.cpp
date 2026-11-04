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

Brick::Brick()
    : x_pos_(0.0f),
      y_pos_(0.0f),
      width_(20.0f),
      height_(10.0f),
      destroyed_(false) {}

void Brick::destroy() {
  destroyed_ = true;
}

bool Brick::isDestroyed() const {
  return destroyed_;
}

float Brick::getPositionX() const {
  return x_pos_;
}

float Brick::getPositionY() const {
  return y_pos_;
}

float Brick::getWidth() const {
  return width_;
}

float Brick::getHeight() const {
  return height_;
}

void Brick::setPositionX(float x) {
  x_pos_ = x;
}

void Brick::setPositionY(float y) {
  y_pos_ = y;
}