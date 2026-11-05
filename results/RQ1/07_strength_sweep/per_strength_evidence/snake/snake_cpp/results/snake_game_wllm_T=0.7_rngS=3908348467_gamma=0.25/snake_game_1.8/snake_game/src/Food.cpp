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
#include <stdexcept>

Food::Food()
    : is_available_(false),
      rng_(std::random_device{}()) {}

Position Food::Generate(const Position& map_size) {
  if (map_size.x <= 0 || map_size.y <= 0) {
    throw std::invalid_argument("Map size must be positive");
  }
  
  // Generate random position within map boundaries
  std::uniform_int_distribution<int> x_dist(0, map_size.x - 1);
  std::uniform_int_distribution<int> y_dist(0, map_size.y - 1);
  
  position_.x = x_dist(rng_);
  position_.y = y_dist(rng_);
  
  is_available_ = true;
  return position_;
}

bool Food::Consume() {
  if (!is_available_) {
    return false;
  }
  
  is_available_ = false;
  return true;
}

bool Food::IsAvailable() const {
  return is_available_;
}