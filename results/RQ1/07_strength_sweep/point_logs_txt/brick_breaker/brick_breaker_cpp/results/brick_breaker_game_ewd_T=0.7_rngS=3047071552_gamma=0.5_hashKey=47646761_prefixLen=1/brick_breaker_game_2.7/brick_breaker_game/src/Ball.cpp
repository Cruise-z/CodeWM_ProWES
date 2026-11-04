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

Ball::Ball(float x, float y, float dx, float dy, float speed)
    : x_(x),
      y_(y),
      dx_(dx),
      dy_(dy),
      speed_(speed) {}

void Ball::move() {
  x_ += dx_ * speed_;
  y_ += dy_ * speed_;
}

float Ball::getPositionX() const {
  return x_;
}

float Ball::getPositionY() const {
  return y_;
}

void Ball::setPosition(float x, float y) {
  x_ = x;
  y_ = y;
}

float Ball::getVelocityX() const {
  return dx_;
}

float Ball::getVelocityY() const {
  return dy_;
}

void Ball::setVelocity(float dx, float dy) {
  dx_ = dx;
  dy_ = dy;
}

void Ball::reset() {
  x_ = 400.0f;
  y_ = 300.0f;
  dx_ = 2.0f;
  dy_ = -2.0f;
  speed_ = 5.0f;
}