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

Snake::Snake() : position_{{0, 0}} {
  // Initialize snake with a single segment at position (0, 0)
}

void Snake::Move(Direction direction) {
  if (position_.empty()) {
    throw std::runtime_error("Cannot move empty snake");
  }

  // Get the current head position
  auto head = position_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::UP:
      head.second -= 1;
      break;
    case Direction::DOWN:
      head.second += 1;
      break;
    case Direction::LEFT:
      head.first -= 1;
      break;
    case Direction::RIGHT:
      head.first += 1;
      break;
  }
  
  // Add new head position to front
  position_.insert(position_.begin(), head);
  
  // Remove tail segment (last element)
  position_.pop_back();
}

void Snake::Grow() {
  if (position_.empty()) {
    throw std::runtime_error("Cannot grow empty snake");
  }
  
  // Get the current tail position
  auto tail = position_.back();
  
  // Add new segment at the tail position
  position_.push_back(tail);
}

const std::vector<std::pair<int, int>>& Snake::GetPosition() const {
  return position_;
}