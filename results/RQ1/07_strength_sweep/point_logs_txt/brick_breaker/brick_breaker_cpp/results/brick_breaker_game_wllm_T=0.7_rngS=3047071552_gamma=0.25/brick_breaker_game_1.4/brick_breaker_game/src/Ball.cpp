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
#include <utility>

Ball::Ball()
    : position_(std::make_pair(400, 300)),  // Default center position
      velocity_(std::make_pair(2, -2)) {     // Default velocity (moving right and up)
}

void Ball::move() {
  // Update position based on velocity
  position_.first += velocity_.first;
  position_.second += velocity_.second;
}

std::pair<int, int> Ball::getPosition() const {
  return position_;
}

void Ball::setPosition(int x, int y) {
  position_.first = x;
  position_.second = y;
}

std::pair<int, int> Ball::getVelocity() const {
  return velocity_;
}

void Ball::setVelocity(int x, int y) {
  velocity_.first = x;
  velocity_.second = y;
}