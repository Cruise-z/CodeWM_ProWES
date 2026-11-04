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

Snake::Snake(const Position& start_position, int initial_length)
    : current_direction_(Direction::kRight) {
  // Initialize snake segments with the starting position
  for (int i = 0; i < initial_length; ++i) {
    segments_.push_back({start_position.x - i, start_position.y});
  }
}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on direction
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
  
  // Insert new head at the beginning
  segments_.insert(segments_.begin(), new_head);
  
  // Remove tail (last segment)
  segments_.pop_back();
}

void Snake::Grow() {
  // Get the position of the tail
  Position tail = segments_.back();
  
  // Add a new segment at the tail position
  segments_.push_back(tail);
}

Position Snake::GetHead() const {
  return segments_.front();
}

int Snake::GetLength() const {
  return static_cast<int>(segments_.size());
}