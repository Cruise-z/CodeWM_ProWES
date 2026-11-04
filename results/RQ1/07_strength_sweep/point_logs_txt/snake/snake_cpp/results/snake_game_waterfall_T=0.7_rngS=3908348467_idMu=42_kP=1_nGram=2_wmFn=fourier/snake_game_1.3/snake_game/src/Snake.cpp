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
  // Initialize snake with a single segment at position (10, 10)
  body_.push_back({10, 10});
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Get current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::kUp:
      head[1] -= 1;
      break;
    case Direction::kDown:
      head[1] += 1;
      break;
    case Direction::kLeft:
      head[0] -= 1;
      break;
    case Direction::kRight:
      head[0] += 1;
      break;
  }
  
  // Insert new head position at the beginning of body
  body_.insert(body_.begin(), head);
  
  // Remove the tail segment (unless we're growing)
  body_.pop_back();
}

void Snake::Grow() {
  // Get the position of the tail segment
  auto tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

std::vector<int> Snake::GetHeadPosition() const {
  return body_.front();
}

int Snake::GetLength() const {
  return static_cast<int>(body_.size());
}

void Snake::SetPosition(const std::vector<int>& position) {
  if (!body_.empty()) {
    body_.front() = position;
  }
}