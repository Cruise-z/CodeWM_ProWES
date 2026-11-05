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
      y_(400),      // Default y position
      width_(80),   // Default width
      height_(10) {  // Default height
}

void Paddle::moveLeft() {
  // Move the paddle left by 10 pixels
  x_ -= 10;
}

void Paddle::moveRight() {
  // Move the paddle right by 10 pixels
  x_ += 10;
}

void Paddle::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

int Paddle::getPositionX() const {
  return x_;
}

int Paddle::getPositionY() const {
  return y_;
}