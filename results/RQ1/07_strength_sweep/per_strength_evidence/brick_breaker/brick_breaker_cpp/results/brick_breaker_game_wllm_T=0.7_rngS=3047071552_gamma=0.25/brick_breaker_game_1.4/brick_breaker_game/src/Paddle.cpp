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
#include <utility>

Paddle::Paddle()
    : position_(std::make_pair(375, 550)) {  // Default position near bottom center
}

void Paddle::move(int delta) {
  // Update x position based on delta
  position_.first += delta;
}

std::pair<int, int> Paddle::getPosition() const {
  return position_;
}

void Paddle::setPosition(int x, int y) {
  position_.first = x;
  position_.second = y;
}