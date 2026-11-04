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

Ball::Ball()
    : x_(100),
      y_(100),
      vx_(2),
      vy_(2) {}

void Ball::move() {
  x_ += vx_;
  y_ += vy_;
}

int Ball::getPositionX() const {
  return x_;
}

int Ball::getPositionY() const {
  return y_;
}

void Ball::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

int Ball::getVelocityX() const {
  return vx_;
}

int Ball::getVelocityY() const {
  return vy_;
}

void Ball::setVelocity(int vx, int vy) {
  vx_ = vx;
  vy_ = vy;
}