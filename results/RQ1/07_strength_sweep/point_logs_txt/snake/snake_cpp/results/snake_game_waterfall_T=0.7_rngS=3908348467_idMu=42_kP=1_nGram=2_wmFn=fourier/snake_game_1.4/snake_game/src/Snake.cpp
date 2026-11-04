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

Snake::Snake() : Snake(Position(0, 0)) {}

Snake::Snake(const Position& initial_position)
    : segments_({initial_position}), current_direction_(Direction::kRight) {}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = segments_.front();
  switch (direction) {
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
  
  // Insert new head position at the beginning of segments
  segments_.insert(segments_.begin(), new_head);
}

void Snake::Grow() {
  // Grow by adding a new segment at the tail (last element)
  // This effectively increases the snake length by 1
  segments_.push_back(segments_.back());
}

Position Snake::GetHeadPosition() const {
  return segments_.empty() ? Position(0, 0) : segments_.front();
}

size_t Snake::GetLength() const {
  return segments_.size();
}

void Snake::SetPosition(const Position& position) {
  if (!segments_.empty()) {
    segments_.front() = position;
  }
}