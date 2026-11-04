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

#include "Snake.h"
#include <algorithm>

namespace snake_game {

Snake::Snake(std::pair<int, int> start_position)
    : positions_({start_position}), direction_({1, 0}) {}

void Snake::move() {
  if (positions_.empty()) {
    return;
  }

  // Calculate new head position based on direction
  auto head = positions_.front();
  auto new_head = std::make_pair(head.first + direction_.first,
                                 head.second + direction_.second);
  
  // Insert new head at the beginning
  positions_.insert(positions_.begin(), new_head);
  
  // Remove tail (last element)
  positions_.pop_back();
}

void Snake::grow() {
  if (positions_.empty()) {
    return;
  }
  
  // Get the last position (tail)
  auto tail = positions_.back();
  
  // Add new segment at the tail position
  positions_.push_back(tail);
}

int Snake::get_length() const {
  return static_cast<int>(positions_.size());
}

std::pair<int, int> Snake::get_head_position() const {
  if (positions_.empty()) {
    return {0, 0};
  }
  return positions_.front();
}

std::vector<std::pair<int, int>> Snake::get_positions() const {
  return positions_;
}

}  // namespace snake_game