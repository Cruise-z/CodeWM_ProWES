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
    : position_(0, 0),
      width_(100),
      height_(10) {}

void Paddle::move_left() {
  position_.first -= 10;  // Move left by 10 units
}

void Paddle::move_right() {
  position_.first += 10;  // Move right by 10 units
}

int Paddle::get_x() const {
  return position_.first;
}

int Paddle::get_y() const {
  return position_.second;
}

int Paddle::get_width() const {
  return width_;
}

int Paddle::get_height() const {
  return height_;
}

void Paddle::set_position(int x, int y) {
  position_.first = x;
  position_.second = y;
}