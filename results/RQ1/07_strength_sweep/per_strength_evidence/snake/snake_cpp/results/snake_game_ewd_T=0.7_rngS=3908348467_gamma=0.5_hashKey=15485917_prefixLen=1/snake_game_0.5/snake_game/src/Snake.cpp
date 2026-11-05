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

Snake::Snake(const Point& initial_position)
    : segments_{{initial_position}}, direction_(Direction::RIGHT) {}

void Snake::Move() {
  if (segments_.empty()) {
    return;
  }

  // Create a copy of the current segments to calculate new positions
  std::vector<Point> new_segments = segments_;

  // Move the head based on current direction
  Point& head = new_segments[0];
  switch (direction_) {
    case Direction::UP:
      head.first -= 1;
      break;
    case Direction::DOWN:
      head.first += 1;
      break;
    case Direction::LEFT:
      head.second -= 1;
      break;
    case Direction::RIGHT:
      head.second += 1;
      break;
  }

  // Shift all segments forward (except the head which was already moved)
  for (size_t i = segments_.size(); i > 1; --i) {
    new_segments[i - 1] = segments_[i - 2];
  }

  segments_ = new_segments;
}

void Snake::Grow() {
  if (segments_.empty()) {
    return;
  }

  // Add a new segment at the tail (last position)
  Point tail = segments_.back();
  segments_.push_back(tail);
}

size_t Snake::GetLength() const {
  return segments_.size();
}

Point Snake::GetHeadPosition() const {
  if (segments_.empty()) {
    return {0, 0};
  }
  return segments_[0];
}

std::vector<Point> Snake::GetSegments() const {
  return segments_;
}