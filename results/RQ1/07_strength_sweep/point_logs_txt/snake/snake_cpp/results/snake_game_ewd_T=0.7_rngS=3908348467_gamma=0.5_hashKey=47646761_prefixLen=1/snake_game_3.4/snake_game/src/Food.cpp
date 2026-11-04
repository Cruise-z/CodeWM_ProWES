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

#include "Food.h"
#include <algorithm>
#include <limits>

Food::Food()
    : position_({-1, -1}),
      is_active_(false),
      rng_(std::random_device{}()),
      dist_x_(0, std::numeric_limits<int>::max()),
      dist_y_(0, std::numeric_limits<int>::max()) {}

Position Food::Generate() {
  // Generate a new random position for food
  // Note: In a real implementation, we'd want to avoid placing food
  // on top of the snake or other obstacles
  position_ = {dist_x_(rng_), dist_y_(rng_)};
  is_active_ = true;
  return position_;
}

bool Food::Consume() {
  if (is_active_) {
    is_active_ = false;
    return true;
  }
  return false;
}

Position Food::GetPosition() const {
  return is_active_ ? position_ : Position{-1, -1};
}