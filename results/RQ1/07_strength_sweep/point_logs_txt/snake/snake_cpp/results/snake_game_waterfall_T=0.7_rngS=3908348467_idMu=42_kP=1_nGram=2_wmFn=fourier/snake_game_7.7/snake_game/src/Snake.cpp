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

Snake::Snake() : direction_(Direction::kRight) {
  // Initialize snake with three segments at the center
  body_.push_back(Position(9, 10));  // Head
  body_.push_back(Position(8, 10));  // Body
  body_.push_back(Position(7, 10));  // Tail
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = body_[0];
  switch (direction_) {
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
  
  // Insert new head at beginning of body
  body_.insert(body_.begin(), new_head);
  
  // Remove tail segment (unless snake is growing)
  body_.pop_back();
}

void Snake::Grow() {
  // Get the position of the tail segment
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

Position Snake::GetHeadPosition() const {
  return body_.empty() ? Position(0, 0) : body_[0];
}

std::vector<Position> Snake::GetBody() const {
  return body_;
}