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
  // Initialize snake with a single segment at the center of the map
  body_.push_back({10, 10});
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on direction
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
  
  // Add new head position
  body_.insert(body_.begin(), head);
  
  // Remove tail segment (unless we're growing)
  body_.pop_back();
}

void Snake::Grow() {
  // Get the position of the last segment (tail)
  auto tail = body_.back();
  
  // Add new segment at the tail position
  body_.push_back(tail);
}

std::pair<int, int> Snake::GetHeadPosition() const {
  return body_.front();
}

int Snake::GetLength() const {
  return static_cast<int>(body_.size());
}

void Snake::SetPosition(const std::pair<int, int>& position) {
  // Clear existing body and set new head position
  body_.clear();
  body_.push_back(position);
}