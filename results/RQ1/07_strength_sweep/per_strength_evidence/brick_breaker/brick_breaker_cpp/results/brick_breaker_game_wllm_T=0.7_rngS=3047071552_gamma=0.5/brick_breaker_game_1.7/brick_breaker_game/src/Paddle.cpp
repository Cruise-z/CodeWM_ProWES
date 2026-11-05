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
    : x_(200),      // Default x position
      width_(60),    // Default width
      height_(10) {   // Default height
}

void Paddle::moveLeft() {
  x_ -= 10;  // Move left by 10 pixels
}

void Paddle::moveRight() {
  x_ += 10;  // Move right by 10 pixels
}

void Paddle::setPosition(int x) {
  x_ = x;
}

int Paddle::getPositionX() const {
  return x_;
}