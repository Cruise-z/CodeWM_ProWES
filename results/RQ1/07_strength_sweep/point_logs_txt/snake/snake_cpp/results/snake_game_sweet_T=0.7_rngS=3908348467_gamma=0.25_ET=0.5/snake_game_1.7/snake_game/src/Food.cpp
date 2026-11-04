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
    : position_{0, 0},
      rng_(std::random_device{}()),
      dist_x_(0, std::numeric_limits<int32_t>::max()),
      dist_y_(0, std::numeric_limits<int32_t>::max()) {}

Position Food::Generate() {
  // Generate a random position within reasonable bounds
  // For simplicity, we'll use a large range to avoid boundary issues
  position_.x = dist_x_(rng_);
  position_.y = dist_y_(rng_);
  
  return position_;
}

Position Food::Consume() {
  // Return the position of the consumed food
  return position_;
}

Position Food::GetPosition() const {
  return position_;
}