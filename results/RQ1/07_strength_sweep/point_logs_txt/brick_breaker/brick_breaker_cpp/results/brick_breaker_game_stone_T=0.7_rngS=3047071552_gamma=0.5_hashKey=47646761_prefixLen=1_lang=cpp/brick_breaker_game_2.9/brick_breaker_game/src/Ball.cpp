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
      velocity_x_(2.0f),
      velocity_y_(2.0f) {}

void Ball::move() {
  x_ += velocity_x_;
  y_ += velocity_y_;
}

float Ball::getX() const {
  return x_;
}

float Ball::getY() const {
  return y_;
}

void Ball::setPosition(float x, float y) {
  x_ = x;
  y_ = y;
}

float Ball::getVelocityX() const {
  return velocity_x_;
}

float Ball::getVelocityY() const {
  return velocity_y_;
}

void Ball::setVelocity(float vx, float vy) {
  velocity_x_ = vx;
  velocity_y_ = vy;
}