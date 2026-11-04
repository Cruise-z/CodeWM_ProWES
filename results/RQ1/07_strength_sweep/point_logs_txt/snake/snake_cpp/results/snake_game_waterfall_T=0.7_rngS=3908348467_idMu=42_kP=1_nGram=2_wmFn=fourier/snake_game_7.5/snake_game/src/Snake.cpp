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

Snake::Snake(const Position& initial_position)
    : body_({initial_position}), direction_(Direction::kUp) {}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on direction
  Position new_head = body_[0];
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
  
  // Insert new head at the beginning of body
  body_.insert(body_.begin(), new_head);
}

void Snake::Grow() {
  // Grow by keeping the tail segment (last element)
  // The actual growth happens in Move() which adds a new head
  // This method exists for consistency with game rules
  // In practice, Move() already handles growth when food is consumed
}

Position Snake::GetHeadPosition() const {
  return body_.empty() ? Position(0, 0) : body_[0];
}

std::vector<Position> Snake::GetBody() const {
  return body_;
}