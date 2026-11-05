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
    : position_(0.0f, 0.0f),
      width_(50.0f),
      height_(20.0f),
      destroyed_(false) {}

std::pair<float, float> Brick::getPosition() const {
  return position_;
}

void Brick::setPosition(float x, float y) {
  position_.first = x;
  position_.second = y;
}

float Brick::getWidth() const {
  return width_;
}

float Brick::getHeight() const {
  return height_;
}

bool Brick::isDestroyed() const {
  return destroyed_;
}

void Brick::destroy() {
  destroyed_ = true;
}