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
    : x_(0.0f),
      y_(0.0f),
      destroyed_(false) {}

float Brick::getX() const {
  return x_;
}

float Brick::getY() const {
  return y_;
}

void Brick::setPosition(float x, float y) {
  x_ = x;
  y_ = y;
}

float Brick::getWidth() const {
  return kWidth;
}

float Brick::getHeight() const {
  return kHeight;
}

bool Brick::isDestroyed() const {
  return destroyed_;
}

void Brick::destroy() {
  destroyed_ = true;
}