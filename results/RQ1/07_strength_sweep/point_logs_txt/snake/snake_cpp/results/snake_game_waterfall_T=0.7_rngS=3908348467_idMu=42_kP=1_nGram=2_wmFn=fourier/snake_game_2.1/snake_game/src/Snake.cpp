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

Snake::Snake(const Position& start_position) {
  // Initialize snake with a single segment at the start position
  segments_.push_back(start_position);
}

void Snake::Move(Direction direction) {
  // Get the current head position
  Position head = segments_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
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
  
  // Remove the tail segment to maintain snake length (unless growing)
  segments_.pop_back();
}

void Snake::Grow() {
  // Get the current tail position
  Position tail = segments_.back();
  
  // Add a new segment at the tail position
  segments_.push_back(tail);
}

Position Snake::GetHeadPosition() const {
  // Return the position of the snake's head (first segment)
  return segments_.empty() ? Position(0, 0) : segments_.front();
}

std::vector<Position> Snake::GetSegments() const {
  // Return all positions of the snake segments
  return segments_;
}