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

Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

void Paddle::move(int delta_x) {
  x_ += delta_x;
}

int Paddle::get_x() const { return x_; }

int Paddle::get_y() const { return y_; }

int Paddle::get_width() const { return width_; }

int Paddle::get_height() const { return height_; }

void Paddle::set_x(int x) { x_ = x; }

void Paddle::set_y(int y) { y_ = y; }

void Paddle::set_width(int width) { width_ = width; }

void Paddle::set_height(int height) { height_ = height; }