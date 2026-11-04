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
      velocity_(0.0f, 0.0f) {}

std::pair<float, float> Ball::getPosition() const {
  return position_;
}

void Ball::setPosition(float x, float y) {
  position_.first = x;
  position_.second = y;
}

std::pair<float, float> Ball::getVelocity() const {
  return velocity_;
}

void Ball::setVelocity(float dx, float dy) {
  velocity_.first = dx;
  velocity_.second = dy;
}

bool Ball::move() {
  position_.first += velocity_.first;
  position_.second += velocity_.second;
  return true;
}