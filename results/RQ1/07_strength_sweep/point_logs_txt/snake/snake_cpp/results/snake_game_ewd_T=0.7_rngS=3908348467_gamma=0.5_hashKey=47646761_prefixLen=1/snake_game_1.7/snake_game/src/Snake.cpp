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

Snake::Snake(std::pair<int, int> initial_position)
    : body_{initial_position}, direction_(Direction::kRight) {}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  auto head = body_.front();
  switch (direction_) {
    case Direction::kUp:
      head.second -= 1;
      break;
    case Direction::kDown:
      head.second += 1;
      break;
    case Direction::kLeft:
      head.first -= 1;
      break;
    case Direction::kRight:
      head.first += 1;
      break;
  }
  
  // Add new head position to front
  body_.insert(body_.begin(), head);
}

void Snake::Grow() {
  // Simply add a new segment at the tail (last element)
  // This assumes the snake has at least one segment
  if (!body_.empty()) {
    body_.push_back(body_.back());
  }
}

int Snake::GetLength() const {
  return static_cast<int>(body_.size());
}

std::pair<int, int> Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return std::make_pair(0, 0);
  }
  return body_.front();
}

std::vector<std::pair<int, int>> Snake::GetPositions() const {
  return body_;
}