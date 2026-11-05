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
      is_present_(false),
      rng_(std::random_device{}()),
      dist_x_(0, Map().GetWidth() - 1),
      dist_y_(0, Map().GetHeight() - 1) {}

Position Food::Generate() {
  // Generate a new random position within map boundaries
  position_.x = dist_x_(rng_);
  position_.y = dist_y_(rng_);
  
  // Mark food as present
  is_present_ = true;
  
  return position_;
}

Position Food::Consume() {
  if (!is_present_) {
    throw std::runtime_error("Cannot consume food that is not present");
  }
  
  // Return the position of the consumed food
  Position consumed_position = position_;
  
  // Mark food as absent
  is_present_ = false;
  
  return consumed_position;
}

Position Food::GetPosition() const {
  return position_;
}

bool Food::IsPresent() const {
  return is_present_;
}