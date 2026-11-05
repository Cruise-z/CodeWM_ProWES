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
#include <stdexcept>

namespace snake_game {

Snake::Snake()
    : direction_(Direction::kRight),
      segments_(kInitialLength) {
  // Initialize snake segments in a horizontal line
  for (int i = 0; i < kInitialLength; ++i) {
    segments_[i] = {kInitialHeadRow, kInitialHeadCol - i};
  }
}

void Snake::Move() {
  if (segments_.empty()) {
    return;
  }

  // Save the current head position
  auto head = segments_.front();

  // Calculate new head position based on direction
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

  // Add new head position to front
  segments_.insert(segments_.begin(), head);

  // Remove tail segment (since we're moving forward)
  segments_.pop_back();
}

void Snake::Grow() {
  if (segments_.empty()) {
    return;
  }

  // Add new segment at the tail position
  segments_.push_back(segments_.back());
}

void Snake::ChangeDirection(Direction direction) {
  // Prevent 180-degree turns
  if ((direction_ == Direction::kUp && direction == Direction::kDown) ||
      (direction_ == Direction::kDown && direction == Direction::kUp) ||
      (direction_ == Direction::kLeft && direction == Direction::kRight) ||
      (direction_ == Direction::kRight && direction == Direction::kLeft)) {
    return;
  }

  direction_ = direction;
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

std::vector<std::pair<int, int>> Snake::GetSegments() const {
  return segments_;
}

bool Snake::HasCollidedWithSelf() const {
  if (segments_.size() < 2) {
    return false;
  }

  // Check if head collides with any body segment
  const auto head = segments_.front();
  return std::any_of(segments_.begin() + 1, segments_.end(),
                    [&head](const std::pair<int, int>& segment) {
                      return segment == head;
                    });
}

}  // namespace snake_game