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
    : position_(0.0f, 0.0f),
      velocity_(1.0f, 1.0f) {}

void Ball::move() {
  position_.first += velocity_.first;
  position_.second += velocity_.second;
}

float Ball::get_x() const {
  return position_.first;
}

float Ball::get_y() const {
  return position_.second;
}

float Ball::get_velocity_x() const {
  return velocity_.first;
}

float Ball::get_velocity_y() const {
  return velocity_.second;
}

void Ball::set_position(float x, float y) {
  position_.first = x;
  position_.second = y;
}

void Ball::set_velocity(float vx, float vy) {
  velocity_.first = vx;
  velocity_.second = vy;
}