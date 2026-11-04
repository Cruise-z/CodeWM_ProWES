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

Snake::Snake(std::pair<int, int> initial_position)
    : positions_({initial_position}) {}

void Snake::Move(Direction direction) {
  if (positions_.empty()) {
    return;
  }

  // Get the current head position
  auto head = positions_.front();

  // Calculate new head position based on direction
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

  // Add new head position to front
  positions_.insert(positions_.begin(), head);
  
  // Remove tail position (unless growing)
  positions_.pop_back();
}

void Snake::Grow() {
  // Get the tail position
  if (positions_.empty()) {
    return;
  }
  
  auto tail = positions_.back();
  
  // Add new segment at the tail position
  positions_.push_back(tail);
}

int Snake::GetLength() const {
  return static_cast<int>(positions_.size());
}

std::pair<int, int> Snake::GetHeadPosition() const {
  if (positions_.empty()) {
    return {0, 0};
  }
  return positions_.front();
}

std::vector<std::pair<int, int>> Snake::GetPositions() const {
  return positions_;
}