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
    : x_(0), 
      y_(0), 
      width_(10), 
      height_(10), 
      active_(true) {}

std::string Brick::destroy() {
  active_ = false;
  return "Brick destroyed successfully";
}

void Brick::set_position(int x, int y) {
  x_ = x;
  y_ = y;
}

void Brick::set_size(int width, int height) {
  width_ = width;
  height_ = height;
}

int Brick::get_x() const {
  return x_;
}

int Brick::get_y() const {
  return y_;
}

int Brick::get_width() const {
  return width_;
}

int Brick::get_height() const {
  return height_;
}

bool Brick::is_active() const {
  return active_;
}