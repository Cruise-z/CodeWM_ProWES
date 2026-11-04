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

Paddle::Paddle() : position_(100, 200) {}

void Paddle::setPosition(int x, int y) {
  position_ = std::make_pair(x, y);
}

std::pair<int, int> Paddle::getPosition() const {
  return position_;
}

void Paddle::moveLeft() {
  position_ = std::make_pair(position_.first - kMoveDelta, position_.second);
}

void Paddle::moveRight() {
  position_ = std::make_pair(position_.first + kMoveDelta, position_.second);
}