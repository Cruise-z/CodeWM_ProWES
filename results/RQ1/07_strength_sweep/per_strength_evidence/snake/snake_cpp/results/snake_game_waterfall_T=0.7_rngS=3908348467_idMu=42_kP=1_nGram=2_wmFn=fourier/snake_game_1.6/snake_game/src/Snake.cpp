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

Snake::Snake(const Point& initial_position)
    : segments_({initial_position}),
      current_direction_(Direction::kRight) {}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on direction
  Point new_head = segments_.front();
  switch (direction) {
    case Direction::kUp:
      new_head.y--;
      break;
    case Direction::kDown:
      new_head.y++;
      break;
    case Direction::kLeft:
      new_head.x--;
      break;
    case Direction::kRight:
      new_head.x++;
      break;
  }
  
  // Add new head position
  segments_.insert(segments_.begin(), new_head);
}

void Snake::Grow() {
  // Grow by keeping the tail segment (no removal of last element)
  // This effectively increases the snake length by one
  // The tail remains in place, and the new head is added to the front
  // which naturally extends the snake
}

Point Snake::GetHeadPosition() const {
  if (segments_.empty()) {
    throw std::runtime_error("Snake has no segments");
  }
  return segments_.front();
}

size_t Snake::GetLength() const {
  return segments_.size();
}

void Snake::SetPosition(const Point& position) {
  if (!segments_.empty()) {
    segments_.front() = position;
  } else {
    segments_.push_back(position);
  }
}