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
    : x_(0.0f),
      y_(0.0f),
      dx_(0.0f),
      dy_(0.0f) {}

void Ball::setPosition(float x, float y) {
  x_ = x;
  y_ = y;
}

void Ball::getPosition(float* x, float* y) const {
  *x = x_;
  *y = y_;
}

void Ball::setVelocity(float dx, float dy) {
  dx_ = dx;
  dy_ = dy;
}

void Ball::getVelocity(float* dx, float* dy) const {
  *dx = dx_;
  *dy = dy_;
}

void Ball::move() {
  x_ += dx_;
  y_ += dy_;
}