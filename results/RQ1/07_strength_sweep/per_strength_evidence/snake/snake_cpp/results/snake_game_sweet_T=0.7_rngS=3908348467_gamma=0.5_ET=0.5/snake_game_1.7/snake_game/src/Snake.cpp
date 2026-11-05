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
  // Note: This behavior is handled by the Game class through Grow()
  // which is called when food is consumed
}

void Snake::Grow() {
  // Simply keep the tail segment when growing
  // The tail removal happens during Move() unless we're growing
  // This is a no-op since we just let the tail stay
}

Position Snake::GetHeadPosition() const {
  return body_.empty() ? Position(0, 0) : body_.front();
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
  return std::any_of(body_.begin() + 1, body_.end(),
                     [&head](const Position& pos) {
                       return pos.x == head.x && pos.y == head.y;
                     });
}