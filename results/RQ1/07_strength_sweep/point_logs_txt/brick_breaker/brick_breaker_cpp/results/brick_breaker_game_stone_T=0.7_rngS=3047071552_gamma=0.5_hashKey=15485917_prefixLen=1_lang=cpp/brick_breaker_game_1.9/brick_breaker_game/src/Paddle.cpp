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

Paddle::Paddle() : x_(0), y_(0), dx_(0), dy_(0) {}

void Paddle::move() {
  x_ += dx_;
  y_ += dy_;
}

void Paddle::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

void Paddle::setVelocity(int dx, int dy) {
  dx_ = dx;
  dy_ = dy;
}

int Paddle::getX() const {
  return x_;
}

int Paddle::getY() const {
  return y_;
}

int Paddle::getDx() const {
  return dx_;
}

int Paddle::getDy() const {
  return dy_;
}