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

Food::Food() : position_({0, 0}), consumed_(true), rng_(std::random_device{}()) {}

void Food::generate(int max_x, int max_y) {
  if (max_x < 0 || max_y < 0) {
    throw std::invalid_argument("Map dimensions must be non-negative");
  }
  
  // Create a uniform distribution for x and y coordinates
  std::uniform_int_distribution<int> x_dist(0, max_x);
  std::uniform_int_distribution<int> y_dist(0, max_y);
  
  // Generate random position
  position_ = {x_dist(rng_), y_dist(rng_)};
  consumed_ = false;
}

std::pair<int, int> Food::consume() {
  if (consumed_) {
    throw std::logic_error("Cannot consume already consumed food");
  }
  
  consumed_ = true;
  return position_;
}

bool Food::is_consumed() const {
  return consumed_;
}

std::pair<int, int> Food::get_position() const {
  return position_;
}