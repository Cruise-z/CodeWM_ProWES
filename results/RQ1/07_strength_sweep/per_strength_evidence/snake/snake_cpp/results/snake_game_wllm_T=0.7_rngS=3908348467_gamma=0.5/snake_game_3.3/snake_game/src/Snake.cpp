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
      direction_(Direction::kRight) {}  // Default direction is right

void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  Position head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::kUp:
      head.y -= 1;
      break;
    case Direction::kDown:
      head.y += 1;
      break;
    case Direction::kLeft:
      head.x -= 1;
      break;
    case Direction::kRight:
      head.x += 1;
      break;
  }
  
  // Add new head position to the front
  body_.insert(body_.begin(), head);
  
  // Remove the tail (unless growing)
  body_.pop_back();
}

void Snake::Grow() {
  // Get the current tail position
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    throw std::runtime_error("Snake has no body segments");
  }
  return body_.front();
}

std::vector<Position> Snake::GetBody() const {
  return body_;
}

void Snake::ChangeDirection(Direction direction) {
  // Prevent 180-degree turns
  if ((direction_ == Direction::kUp && direction == Direction::kDown) ||
      (direction_ == Direction::kDown && direction == Direction::kUp) ||
      (direction_ == Direction::kLeft && direction == Direction::kRight) ||
      (direction_ == Direction::kRight && direction == Direction::kLeft)) {
    return;
  }
  
  direction_ = direction;
}