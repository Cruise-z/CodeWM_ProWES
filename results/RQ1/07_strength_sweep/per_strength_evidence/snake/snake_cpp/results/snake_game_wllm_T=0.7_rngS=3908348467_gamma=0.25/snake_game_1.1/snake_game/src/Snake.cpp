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
  
  // Get current head position
  Position head = segments_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::kUp:
      head.y -= 1;
      break;
    case Direction::kDown:
      head.y += 1;
      break;
    case Direction::kLeft:
      head.x -= 1;
      break;
    case Direction::kRight:
      head.x += 1;
      break;
  }
  
  // Add new head position
  segments_.insert(segments_.begin(), head);
  
  // Remove tail segment (unless we're growing)
  segments_.pop_back();
}

void Snake::Grow() {
  // Get current tail position
  Position tail = segments_.back();
  
  // Add new segment at tail position
  segments_.push_back(tail);
}

Position Snake::GetHeadPosition() const {
  return segments_.empty() ? Position{0, 0} : segments_.front();
}

void Snake::SetHeadPosition(Position position) {
  if (!segments_.empty()) {
    segments_.front() = position;
  } else {
    segments_.push_back(position);
  }
}

std::vector<Position> Snake::GetSegments() const {
  return segments_;
}