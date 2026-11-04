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

Snake::Snake()
    : direction_(Direction::kRight),
      segments_() {
  // Initialize snake with initial length and position
  for (int i = 0; i < kInitialLength; ++i) {
    segments_.push_back({kInitialHeadRow, kInitialHeadCol - i});
  }
}

void Snake::Move() {
  if (segments_.empty()) {
    return;
  }

  // Save the current tail position before moving
  auto tail = segments_.back();

  // Calculate new head position based on direction
  auto head = segments_.front();
  switch (direction_) {
    case Direction::kUp:
      head.first -= 1;
      break;
    case Direction::kDown:
      head.first += 1;
      break;
    case Direction::kLeft:
      head.second -= 1;
      break;
    case Direction::kRight:
      head.second += 1;
      break;
  }

  // Insert new head at front
  segments_.insert(segments_.begin(), head);

  // Remove tail
  segments_.pop_back();
}

void Snake::Grow() {
  if (segments_.empty()) {
    return;
  }

  // Add new segment at the tail position
  segments_.push_back(segments_.back());
}

std::pair<int, int> Snake::GetHeadPosition() const {
  if (segments_.empty()) {
    return {0, 0};
  }
  return segments_.front();
}

Snake::Direction Snake::GetDirection() const {
  return direction_;
}

void Snake::SetDirection(Direction direction) {
  // Prevent 180-degree turns
  if ((direction == Direction::kUp && direction_ != Direction::kDown) ||
      (direction == Direction::kDown && direction_ != Direction::kUp) ||
      (direction == Direction::kLeft && direction_ != Direction::kRight) ||
      (direction == Direction::kRight && direction_ != Direction::kLeft)) {
    direction_ = direction;
  }
}

const std::vector<std::pair<int, int>>& Snake::GetSegments() const {
  return segments_;
}

void Snake::Reset() {
  segments_.clear();
  for (int i = 0; i < kInitialLength; ++i) {
    segments_.push_back({kInitialHeadRow, kInitialHeadCol - i});
  }
  direction_ = Direction::kRight;
}

}  // namespace snake_game