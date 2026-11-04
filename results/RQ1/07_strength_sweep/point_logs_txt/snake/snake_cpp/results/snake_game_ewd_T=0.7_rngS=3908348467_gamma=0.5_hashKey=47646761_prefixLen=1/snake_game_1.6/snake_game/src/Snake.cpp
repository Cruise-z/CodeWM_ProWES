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

Snake::Snake(std::pair<int, int> head_position)
    : positions_({head_position}), current_direction_(Direction::kRight) {}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on current direction
  auto head = positions_.front();
  switch (direction) {
    case Direction::kUp:
      head.second -= 1;
      break;
    case Direction::kDown:
      head.second += 1;
      break;
    case Direction::kLeft:
      head.first -= 1;
      break;
    case Direction::kRight:
      head.first += 1;
      break;
  }
  
  // Insert new head position at the beginning
  positions_.insert(positions_.begin(), head);
}

void Snake::Grow() {
  // Simply add another segment at the tail (last position)
  // This assumes that the snake always moves forward, so the tail is the last element
  if (!positions_.empty()) {
    positions_.push_back(positions_.back());
  }
}

size_t Snake::GetLength() const {
  return positions_.size();
}

std::pair<int, int> Snake::GetHeadPosition() const {
  if (positions_.empty()) {
    return {0, 0};  // Return default position if snake is empty
  }
  return positions_.front();
}

std::vector<std::pair<int, int>> Snake::GetPositions() const {
  return positions_;
}