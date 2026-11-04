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

Snake::Snake() : Snake({5, 5}) {}

Snake::Snake(Position initial_position) {
  body_.push_back(initial_position);
}

void Snake::Move(Direction direction) {
  if (body_.empty()) {
    return;
  }

  // Get the current head position
  Position head = body_[0];
  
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
  
  // Shift all body segments forward
  for (size_t i = body_.size(); i > 0; --i) {
    if (i > 0) {
      body_[i] = body_[i-1];
    }
  }
  
  // Place the new head position
  body_[0] = head;
}

void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Add a new segment at the tail position
  Position tail = body_.back();
  body_.push_back(tail);
}

const std::vector<Position>& Snake::GetPosition() const {
  return body_;
}

Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};  // Return default position if snake is empty
  }
  return body_[0];
}