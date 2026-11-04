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

Snake::Snake()
    : positions_{{10, 10}},  // Start at center of default 20x20 map
      direction_{0, 1} {      // Initially moving upwards
}

void Snake::move() {
  if (positions_.empty()) {
    return;
  }

  // Get the current head position
  auto head = positions_.front();
  
  // Calculate new head position based on direction
  auto new_head = std::make_pair(head.first + direction_.first,
                                 head.second + direction_.second);
  
  // Insert new head at the beginning of the positions vector
  positions_.insert(positions_.begin(), new_head);
  
  // Remove the tail (last element) to simulate movement
  positions_.pop_back();
}

void Snake::grow() {
  if (positions_.empty()) {
    return;
  }
  
  // Get the tail position (last element)
  auto tail = positions_.back();
  
  // Add a new segment at the tail position
  positions_.push_back(tail);
}

void Snake::set_direction(std::pair<int, int> direction) {
  // Prevent 180-degree turns (can't reverse direction)
  if ((direction.first != 0 && direction.first == -direction_.first) ||
      (direction.second != 0 && direction.second == -direction_.second)) {
    return;
  }
  
  direction_ = direction;
}

std::pair<int, int> Snake::get_direction() const {
  return direction_;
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