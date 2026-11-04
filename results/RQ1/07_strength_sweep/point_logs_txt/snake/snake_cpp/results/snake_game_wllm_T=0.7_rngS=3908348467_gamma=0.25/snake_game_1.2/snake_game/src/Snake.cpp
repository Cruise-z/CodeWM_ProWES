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
    : segments_{{0, 0}},  // Initialize with one segment at origin
      direction_(Direction::kRight) {
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = segments_.front();
  switch (direction_) {
    case Direction::kUp:
      new_head.y -= 1;
      break;
    case Direction::kDown:
      new_head.y += 1;
      break;
    case Direction::kLeft:
      new_head.x -= 1;
      break;
    case Direction::kRight:
      new_head.x += 1;
      break;
  }
  
  // Add new head position to front
  segments_.insert(segments_.begin(), new_head);
}

void Snake::Grow() {
  // Add a new segment at the tail (last position)
  if (!segments_.empty()) {
    segments_.push_back(segments_.back());
  }
}

Position Snake::GetHeadPosition() const {
  return segments_.empty() ? Position{0, 0} : segments_.front();
}

void Snake::SetHeadPosition(Position position) {
  if (!segments_.empty()) {
    segments_.front() = position;
  }
}

std::vector<Position> Snake::GetSegments() const {
  return segments_;
}