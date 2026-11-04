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

Snake::Snake(const Position& head_position)
    : body_({head_position}), current_direction_(Direction::kRight) {
  // Initialize snake with a single segment at the specified head position
  // Default direction is set to right
}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = body_.front();
  switch (direction) {
    case Direction::kUp:
      new_head.second -= 1;
      break;
    case Direction::kDown:
      new_head.second += 1;
      break;
    case Direction::kLeft:
      new_head.first -= 1;
      break;
    case Direction::kRight:
      new_head.first += 1;
      break;
  }
  
  // Insert new head position at the beginning of the body vector
  body_.insert(body_.begin(), new_head);
}

void Snake::Grow() {
  // Simply add a duplicate of the tail segment to increase length
  // This effectively adds a new segment at the end
  if (!body_.empty()) {
    body_.push_back(body_.back());
  }
}

size_t Snake::GetLength() const {
  return body_.size();
}

Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};  // Return default position if snake is empty
  }
  return body_.front();
}

const std::vector<Position>& Snake::GetBody() const {
  return body_;
}