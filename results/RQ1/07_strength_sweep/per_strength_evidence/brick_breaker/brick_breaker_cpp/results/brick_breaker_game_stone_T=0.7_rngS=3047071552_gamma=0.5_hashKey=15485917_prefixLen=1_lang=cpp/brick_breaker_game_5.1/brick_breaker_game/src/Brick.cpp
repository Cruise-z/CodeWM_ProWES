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
    : position_(0, 0),
      width_(50),
      height_(20),
      destroyed_(false) {}

void Brick::destroy() {
  destroyed_ = true;
}

bool Brick::is_destroyed() const {
  return destroyed_;
}

int Brick::get_x() const {
  return position_.first;
}

int Brick::get_y() const {
  return position_.second;
}

int Brick::get_width() const {
  return width_;
}

int Brick::get_height() const {
  return height_;
}

void Brick::set_position(int x, int y) {
  position_.first = x;
  position_.second = y;
}

void Brick::set_size(int width, int height) {
  width_ = width;
  height_ = height;
}