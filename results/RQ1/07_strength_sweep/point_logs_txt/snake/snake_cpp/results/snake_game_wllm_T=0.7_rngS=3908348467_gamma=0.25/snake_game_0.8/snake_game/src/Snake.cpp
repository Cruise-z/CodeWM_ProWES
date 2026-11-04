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
#include <stdexcept>

Snake::Snake(const Position& initial_position)
    : positions_({initial_position}), current_direction_(Direction::RIGHT) {}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Get current head position
  Position head = positions_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::UP:
      head.y -= 1;
      break;
    case Direction::DOWN:
      head.y += 1;
      break;
    case Direction::LEFT:
      head.x -= 1;
      break;
    case Direction::RIGHT:
      head.x += 1;
      break;
  }
  
  // Insert new head position at the beginning
  positions_.insert(positions_.begin(), head);
  
  // Remove tail (last element)
  positions_.pop_back();
}

void Snake::Grow() {
  // Get the last position (tail)
  Position tail = positions_.back();
  
  // Add new segment at the tail position
  positions_.push_back(tail);
}

size_t Snake::GetLength() const {
  return positions_.size();
}

Position Snake::GetHeadPosition() const {
  if (positions_.empty()) {
    throw std::runtime_error("Snake has no positions");
  }
  return positions_.front();
}

std::vector<Position> Snake::GetPositions() const {
  return positions_;
}