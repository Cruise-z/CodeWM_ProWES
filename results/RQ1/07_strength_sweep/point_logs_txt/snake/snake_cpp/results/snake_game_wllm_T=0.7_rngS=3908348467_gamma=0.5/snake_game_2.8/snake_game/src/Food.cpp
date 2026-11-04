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

Food::Food() : position_({0, 0}), is_active_(false), rng_(std::random_device{}()) {
  // Initialize food as inactive
}

void Food::Generate(int width, int height) {
  if (width <= 0 || height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
  
  // Generate random position within map boundaries
  std::uniform_int_distribution<int> x_dist(0, width - 1);
  std::uniform_int_distribution<int> y_dist(0, height - 1);
  
  position_ = {x_dist(rng_), y_dist(rng_)};
  is_active_ = true;
}

void Food::Consume() {
  is_active_ = false;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}

bool Food::IsActive() const {
  return is_active_;
}