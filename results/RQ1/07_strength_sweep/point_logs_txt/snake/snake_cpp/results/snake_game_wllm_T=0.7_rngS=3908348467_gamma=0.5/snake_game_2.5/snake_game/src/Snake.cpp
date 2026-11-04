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
    : body_({{0, 0}}),  // Initialize snake with head at origin
      direction_(Direction::kRight) {
}

void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Save current head position
  Position new_head = body_.front();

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

  // Add new head position to front of body
  body_.insert(body_.begin(), new_head);
  
  // Remove tail (unless we're growing)
  body_.pop_back();
}

void Snake::Grow() {
  // Simply add a new segment at the tail position
  // The last segment will be removed in the next Move() call
  // unless we want to keep the tail
  if (!body_.empty()) {
    body_.push_back(body_.back());
  }
}

Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};  // Return default position if snake is empty
  }
  return body_.front();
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
    return;  // Ignore invalid direction change
  }
  
  direction_ = direction;
}

Direction Snake::GetDirection() const {
  return direction_;
}