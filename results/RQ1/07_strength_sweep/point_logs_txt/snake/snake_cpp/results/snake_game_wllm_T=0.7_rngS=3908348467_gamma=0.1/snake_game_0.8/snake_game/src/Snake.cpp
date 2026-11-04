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
#include <stdexcept>

Snake::Snake(std::pair<int, int> initial_position)
    : positions_({initial_position}), current_direction_(Direction::RIGHT) {}

void Snake::Move(Direction direction) {
  // Store current head position
  auto head = positions_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::UP:
      head.second -= 1;
      break;
    case Direction::DOWN:
      head.second += 1;
      break;
    case Direction::LEFT:
      head.first -= 1;
      break;
    case Direction::RIGHT:
      head.first += 1;
      break;
  }
  
  // Update direction
  current_direction_ = direction;
  
  // Add new head position to front
  positions_.insert(positions_.begin(), head);
}

void Snake::Grow() {
  // Add a new segment at the tail (last position)
  if (!positions_.empty()) {
    positions_.push_back(positions_.back());
  }
}

size_t Snake::GetLength() const {
  return positions_.size();
}

std::pair<int, int> Snake::GetHeadPosition() const {
  if (positions_.empty()) {
    throw std::runtime_error("Snake has no positions");
  }
  return positions_.front();
}

const std::vector<std::pair<int, int>>& Snake::GetPositions() const {
  return positions_;
}