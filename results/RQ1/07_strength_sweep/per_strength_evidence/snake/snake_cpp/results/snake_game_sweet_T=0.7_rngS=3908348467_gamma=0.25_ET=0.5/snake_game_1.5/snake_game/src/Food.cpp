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
      rng_(std::random_device{}()),
      dist_x_(0, 19),   // Default range for X coordinate
      dist_y_(0, 19) {  // Default range for Y coordinate
}

Position Food::Generate() {
  // Generate a new random position for the food
  position_.x = dist_x_(rng_);
  position_.y = dist_y_(rng_);
  
  return position_;
}

Position Food::Consume() {
  // In a real implementation, this might mark the food as consumed
  // and return its position for scoring or other purposes
  return position_;
}

Position Food::GetPosition() const {
  return position_;
}