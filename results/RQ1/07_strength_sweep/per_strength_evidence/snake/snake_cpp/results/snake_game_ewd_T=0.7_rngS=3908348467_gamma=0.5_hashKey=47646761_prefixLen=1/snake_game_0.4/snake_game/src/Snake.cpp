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

Snake::Snake() : positions_{{10, 10}}, current_direction_(Direction::kRight) {
  // Initialize snake with one segment at center of map (default 20x20)
  // This is a simple initialization - in a real game this might be more complex
}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = positions_.front();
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
  
  // Insert new head position at beginning of vector
  positions_.insert(positions_.begin(), new_head);
  
  // Remove tail segment (last element) to simulate movement
  positions_.pop_back();
}

void Snake::Grow() {
  // Add a new segment at the tail position
  if (!positions_.empty()) {
    Position tail = positions_.back();
    positions_.push_back(tail);
  }
}

void Snake::SetPosition(const Position& position) {
  if (!positions_.empty()) {
    positions_[0] = position;
  }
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

size_t Snake::GetLength() const {
  return positions_.size();
}