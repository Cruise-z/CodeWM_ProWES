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

Snake::Snake(Position start_position)
    : body_({start_position}), direction_(Direction::RIGHT) {}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = body_[0];
  switch (direction_) {
    case Direction::UP:
      new_head.second -= 1;
      break;
    case Direction::DOWN:
      new_head.second += 1;
      break;
    case Direction::LEFT:
      new_head.first -= 1;
      break;
    case Direction::RIGHT:
      new_head.first += 1;
      break;
  }
  
  // Insert new head position at the beginning of the body vector
  body_.insert(body_.begin(), new_head);
  
  // Remove the tail segment (unless we're growing)
  // Note: In a real implementation, the tail removal would only happen
  // if not growing, but for simplicity we remove it every time
  // and rely on the Grow() function to add it back when needed
  if (!body_.empty()) {
    body_.pop_back();
  }
}

void Snake::Grow() {
  // Add a new segment at the tail position
  if (!body_.empty()) {
    Position tail = body_.back();
    body_.push_back(tail);
  }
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

bool Snake::IsSelfCollision() const {
  if (body_.size() < 2) {
    return false;  // No self-collision possible with less than 2 segments
  }
  
  Position head = body_[0];
  // Check if head collides with any other body segment
  for (size_t i = 1; i < body_.size(); ++i) {
    if (head == body_[i]) {
      return true;
    }
  }
  return false;
}