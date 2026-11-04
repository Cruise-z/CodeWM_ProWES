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
    : segments_({initial_position}) {}

void Snake::Move(Direction direction) {
  if (segments_.empty()) {
    return;
  }

  // Get the current head position
  auto head = segments_.front();
  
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
  
  // Add new head position
  segments_.insert(segments_.begin(), head);
  
  // Remove tail segment (unless we're growing)
  segments_.pop_back();
}

void Snake::Grow() {
  // Get the current tail position
  if (segments_.empty()) {
    return;
  }
  
  auto tail = segments_.back();
  segments_.push_back(tail);
}

size_t Snake::GetSize() const {
  return segments_.size();
}

std::pair<int, int> Snake::GetHeadPosition() const {
  if (segments_.empty()) {
    return std::make_pair(0, 0);
  }
  return segments_.front();
}

std::vector<std::pair<int, int>> Snake::GetPositions() const {
  return segments_;
}