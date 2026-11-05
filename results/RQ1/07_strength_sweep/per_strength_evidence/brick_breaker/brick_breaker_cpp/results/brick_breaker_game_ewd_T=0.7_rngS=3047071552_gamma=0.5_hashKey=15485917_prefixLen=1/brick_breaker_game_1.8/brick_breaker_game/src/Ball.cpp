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

Ball::Ball() : x_(0), y_(0), dx_(0), dy_(0) {}

std::string Ball::move() {
  x_ += dx_;
  y_ += dy_;
  return "Ball moved";
}

void Ball::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

void Ball::setVelocity(int dx, int dy) {
  dx_ = dx;
  dy_ = dy;
}

int Ball::getX() const {
  return x_;
}

int Ball::getY() const {
  return y_;
}

int Ball::getVelocityX() const {
  return dx_;
}

int Ball::getVelocityY() const {
  return dy_;
}