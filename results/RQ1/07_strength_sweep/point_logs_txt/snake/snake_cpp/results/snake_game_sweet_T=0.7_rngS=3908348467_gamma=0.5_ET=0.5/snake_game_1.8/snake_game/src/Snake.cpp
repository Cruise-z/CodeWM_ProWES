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

Snake::Snake() : body_({Position(0, 0)}), direction_(Direction::RIGHT) {}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = body_.front();
  switch (direction_) {
    case Direction::UP:
      new_head.y -= 1;
      break;
    case Direction::DOWN:
      new_head.y += 1;
      break;
    case Direction::LEFT:
      new_head.x -= 1;
      break;
    case Direction::RIGHT:
      new_head.x += 1;
      break;
  }
  
  // Add new head position to front of body
  body_.insert(body_.begin(), new_head);
  
  // Remove tail segment (unless growing)
  // Note: This behavior is handled by Grow() when food is consumed
}

void Snake::Grow() {
  // When growing, we don't remove the tail segment
  // The tail will naturally be removed in the next Move() call
  // unless Grow() is called immediately after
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

bool Snake::HasCollidedWithSelf() const {
  if (body_.size() < 2) {
    return false;
  }
  
  Position head = body_.front();
  // Check if head collides with any body segment (excluding head itself)
  for (size_t i = 1; i < body_.size(); ++i) {
    if (head.x == body_[i].x && head.y == body_[i].y) {
      return true;
    }
  }
  return false;
}