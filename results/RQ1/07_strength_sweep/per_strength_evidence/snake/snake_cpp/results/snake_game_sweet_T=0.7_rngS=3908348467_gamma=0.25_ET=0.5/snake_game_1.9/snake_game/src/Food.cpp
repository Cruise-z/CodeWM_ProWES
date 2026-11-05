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
    : position_{0, 0},
      rng_(rd_()) {
  // Initialize with a random seed
  rng_.seed(rd_());
}

Position Food::Generate() {
  // Generate a random position within map boundaries
  // For simplicity, we'll assume a reasonable range
  // In a real implementation, this would depend on the map size
  std::uniform_int_distribution<int> x_dist(0, 19);
  std::uniform_int_distribution<int> y_dist(0, 19);
  
  position_.x = x_dist(rng_);
  position_.y = y_dist(rng_);
  
  return position_;
}

Position Food::Consume() {
  // Return current position and reset to invalid position
  Position old_position = position_;
  position_.x = -1;
  position_.y = -1;
  return old_position;
}

Position Food::GetPosition() const {
  return position_;
}