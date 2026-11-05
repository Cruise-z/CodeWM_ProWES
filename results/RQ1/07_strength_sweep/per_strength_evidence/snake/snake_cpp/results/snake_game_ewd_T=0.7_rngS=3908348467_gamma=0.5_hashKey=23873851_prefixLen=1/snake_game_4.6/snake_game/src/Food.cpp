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

namespace snake_game {

Food::Food()
    : position_({0, 0}),
      consumed_(true),  // Start as consumed so Generate will place it
      rng_(std::random_device{}()),
      row_dist_(0, 0),
      col_dist_(0, 0) {}

void Food::Generate(int max_row, int max_col) {
  if (max_row < 0 || max_col < 0) {
    throw std::invalid_argument("Map dimensions must be non-negative");
  }
  
  // Update distributions to match new map size
  row_dist_ = std::uniform_int_distribution<int>(0, max_row);
  col_dist_ = std::uniform_int_distribution<int>(0, max_col);
  
  // Generate new random position
  position_ = {row_dist_(rng_), col_dist_(rng_)};
  consumed_ = false;
}

void Food::Consume() {
  consumed_ = true;
}

bool Food::IsConsumed() const {
  return consumed_;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}

}  // namespace snake_game