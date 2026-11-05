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

#include "Ball.h"

Ball::Ball() : x_(0), y_(0), dx_(1), dy_(1) {}

std::string Ball::move() {
  x_ += dx_;
  y_ += dy_;
  return "Ball moved successfully";
}

void Ball::set_position(int x, int y) {
  x_ = x;
  y_ = y;
}

void Ball::set_velocity(int dx, int dy) {
  dx_ = dx;
  dy_ = dy;
}

int Ball::get_x() const {
  return x_;
}

int Ball::get_y() const {
  return y_;
}

int Ball::get_dx() const {
  return dx_;
}

int Ball::get_dy() const {
  return dy_;
}