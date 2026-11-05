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

Snake::Snake(const Point& initial_position)
    : segments_{initial_position}, current_direction_(Direction::RIGHT) {}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on current direction
  Point new_head = segments_.front();
  switch (direction) {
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
  
  // Add new head position
  segments_.insert(segments_.begin(), new_head);
}

void Snake::Grow() {
  // Simply add a new segment at the tail (last element)
  // This effectively increases the snake's length by one
  if (!segments_.empty()) {
    segments_.push_back(segments_.back());
  }
}

uint32_t Snake::GetLength() const {
  return static_cast<uint32_t>(segments_.size());
}

Point Snake::GetHeadPosition() const {
  if (segments_.empty()) {
    throw std::runtime_error("Cannot get head position of empty snake");
  }
  return segments_.front();
}

std::vector<Point> Snake::GetPositions() const {
  return segments_;
}