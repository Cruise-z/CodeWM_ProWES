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

Food::Food() : position_(0, 0), rng_(std::random_device{}()) {}

Position Food::Generate(const Map& map) {
  // Generate a random position within map boundaries
  std::uniform_int_distribution<int> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<int> y_dist(0, map.GetHeight() - 1);
  
  position_ = Position(x_dist(rng_), y_dist(rng_));
  
  return position_;
}

Position Food::Consume() {
  // Return the position of the food before consuming it
  Position consumed_position = position_;
  
  // Reset position to invalid state after consumption
  position_ = Position(-1, -1);
  
  return consumed_position;
}

Position Food::GetPosition() const {
  return position_;
}