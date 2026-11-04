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

Snake::Snake(std::pair<int, int> initial_position)
    : current_direction_(Direction::UP) {
  body_.push_back(initial_position);
}

void Snake::Move(Direction direction) {
  if (body_.empty()) {
    return;
  }

  // Store the current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::UP:
      head.second += 1;
      break;
    case Direction::DOWN:
      head.second -= 1;
      break;
    case Direction::LEFT:
      head.first -= 1;
      break;
    case Direction::RIGHT:
      head.first += 1;
      break;
  }
  
  // Update current direction
  current_direction_ = direction;
  
  // Add new head position
  body_.insert(body_.begin(), head);
  
  // Remove tail (unless we're growing)
  body_.pop_back();
}

void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the position of the last segment (tail)
  auto tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

size_t Snake::GetSize() const {
  return body_.size();
}

std::pair<int, int> Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

std::vector<std::pair<int, int>> Snake::GetPositions() const {
  return body_;
}