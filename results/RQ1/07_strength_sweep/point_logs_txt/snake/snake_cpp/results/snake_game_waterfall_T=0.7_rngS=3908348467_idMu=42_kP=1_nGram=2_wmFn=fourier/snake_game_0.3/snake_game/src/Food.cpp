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
#include <random>

Food::Food()
    : position_{0, 0},
      is_present_(false),
      rng_(std::random_device{}()) {
}

void Food::Generate(const Map& map) {
  if (!is_present_) {
    // Get map bounds
    auto bounds = map.GetBounds();
    
    // Generate random position within map bounds
    std::uniform_int_distribution<int> x_dist(0, bounds.width - 1);
    std::uniform_int_distribution<int> y_dist(0, bounds.height - 1);
    
    position_.x = x_dist(rng_);
    position_.y = y_dist(rng_);
    
    is_present_ = true;
  }
}

void Food::Consume() {
  is_present_ = false;
}

Position Food::GetPosition() const {
  return position_;
}

bool Food::IsPresent() const {
  return is_present_;
}