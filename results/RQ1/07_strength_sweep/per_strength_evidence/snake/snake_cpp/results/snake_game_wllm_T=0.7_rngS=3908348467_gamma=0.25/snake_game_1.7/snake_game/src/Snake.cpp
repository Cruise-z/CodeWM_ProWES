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

Snake::Snake(const Position& start_position, int initial_length)
    : current_direction_(Direction::kRight) {
  if (initial_length <= 0) {
    throw std::invalid_argument("Initial length must be positive");
  }
  
  // Initialize snake segments starting from the head
  for (int i = 0; i < initial_length; ++i) {
    segments_.push_back({start_position.x - i, start_position.y});
  }
}

void Snake::Move(Direction direction) {
  // Store the current head position
  Position new_head = segments_[0];
  
  // Calculate new head position based on direction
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
  
  // Update direction
  current_direction_ = direction;
  
  // Insert new head at beginning
  segments_.insert(segments_.begin(), new_head);
  
  // Remove tail (unless we're growing)
  segments_.pop_back();
}

void Snake::Grow() {
  // Get the position of the tail
  Position tail = segments_.back();
  
  // Add a new segment at the tail position
  segments_.push_back(tail);
}

Position Snake::GetHead() const {
  if (segments_.empty()) {
    throw std::runtime_error("Snake has no segments");
  }
  return segments_[0];
}

int Snake::GetLength() const {
  return static_cast<int>(segments_.size());
}