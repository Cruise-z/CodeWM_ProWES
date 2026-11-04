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
    : direction_(Direction::RIGHT) {
  // Initialize snake with one segment at the initial position
  body_.push_back(initial_position);
}

void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Create a copy of the current head position
  Point new_head = body_.front();

  // Move head according to current direction
  switch (direction_) {
    case Direction::UP:
      new_head.y -= 1;
      break;
    case Direction::DOWN:
      new_head.y += 1;
      break;
    case Direction::LEFT:
      new_head.x -= 1;
      break;
    case Direction::RIGHT:
      new_head.x += 1;
      break;
  }

  // Add new head position to front
  body_.insert(body_.begin(), new_head);
  
  // Remove tail segment (unless we're growing)
  body_.pop_back();
}

void Snake::Grow() {
  // Get the current tail position
  Point tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

Point Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return Point(0, 0);
  }
  return body_.front();
}

uint32_t Snake::GetLength() const {
  return static_cast<uint32_t>(body_.size());
}