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
#include <stdexcept>

Snake::Snake() : Snake(Position(0, 0)) {}

Snake::Snake(const Position& start_pos)
    : body_({start_pos}), current_direction_(Direction::kRight) {}

void Snake::Move(Direction direction) {
  // Prevent 180-degree turns
  if ((direction == Direction::kUp && current_direction_ == Direction::kDown) ||
      (direction == Direction::kDown && current_direction_ == Direction::kUp) ||
      (direction == Direction::kLeft && current_direction_ == Direction::kRight) ||
      (direction == Direction::kRight && current_direction_ == Direction::kLeft)) {
    return;
  }

  current_direction_ = direction;

  // Calculate new head position based on direction
  Position new_head = body_.front();
  switch (direction) {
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

  // Insert new head position at the beginning of the body
  body_.insert(body_.begin(), new_head);
}

void Snake::Grow() {
  // Simply don't remove the tail when growing
  // This effectively increases the size of the snake
}

Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    throw std::runtime_error("Snake has no body");
  }
  return body_.front();
}

std::vector<Position> Snake::GetBodyPositions() const {
  return body_;
}

bool Snake::HasCollisionWithSelf() const {
  if (body_.size() < 2) {
    return false;
  }

  Position head = body_.front();
  // Skip checking against the head itself
  for (size_t i = 1; i < body_.size(); ++i) {
    if (body_[i].x == head.x && body_[i].y == head.y) {
      return true;
    }
  }
  return false;
}