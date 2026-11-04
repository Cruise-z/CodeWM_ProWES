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

Snake::Snake()
    : body_({{0, 0}}),  // Initialize snake with one segment at origin
      direction_(Direction::kRight) {
}

void Snake::Move() {
  if (body_.empty()) {
    return;  // Nothing to move
  }

  // Save the current head position
  Position new_head = body_[0];

  // Calculate new head position based on direction
  switch (direction_) {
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

  // Insert new head position at the beginning of the body vector
  body_.insert(body_.begin(), new_head);
  
  // Remove the tail (last element) to maintain snake length
  body_.pop_back();
}

void Snake::Grow() {
  if (body_.empty()) {
    return;  // Can't grow an empty snake
  }
  
  // Add a new segment at the tail position
  Position tail = body_.back();
  body_.push_back(tail);
}

Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    throw std::runtime_error("Cannot get head position of empty snake");
  }
  return body_[0];
}

std::vector<Position> Snake::GetBodyPositions() const {
  return body_;
}

void Snake::SetDirection(Direction direction) {
  // Prevent 180-degree turns
  if ((direction_ == Direction::kUp && direction == Direction::kDown) ||
      (direction_ == Direction::kDown && direction == Direction::kUp) ||
      (direction_ == Direction::kLeft && direction == Direction::kRight) ||
      (direction_ == Direction::kRight && direction == Direction::kLeft)) {
    return;  // Invalid turn, ignore
  }
  
  direction_ = direction;
}

Direction Snake::GetDirection() const {
  return direction_;
}