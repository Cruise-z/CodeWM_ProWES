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
    : x_(0),
      y_(0),
      width_(60),
      height_(10) {
}

void Paddle::move() {
  // Simple move implementation - in a real game this would be controlled by input
  // For now we just increment the x position
  x_ += 5;
}

int Paddle::getX() const {
  return x_;
}

int Paddle::getY() const {
  return y_;
}

void Paddle::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}