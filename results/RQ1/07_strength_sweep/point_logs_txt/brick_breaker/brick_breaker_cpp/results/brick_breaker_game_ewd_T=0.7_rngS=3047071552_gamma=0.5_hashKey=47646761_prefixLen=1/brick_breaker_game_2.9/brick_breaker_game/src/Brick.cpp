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

Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), alive_(true) {}

void Brick::destroy() {
  alive_ = false;
}

bool Brick::is_alive() const {
  return alive_;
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

void Brick::set_x(int x) {
  x_ = x;
}

void Brick::set_y(int y) {
  y_ = y;
}

void Brick::set_width(int width) {
  width_ = width;
}

void Brick::set_height(int height) {
  height_ = height;
}