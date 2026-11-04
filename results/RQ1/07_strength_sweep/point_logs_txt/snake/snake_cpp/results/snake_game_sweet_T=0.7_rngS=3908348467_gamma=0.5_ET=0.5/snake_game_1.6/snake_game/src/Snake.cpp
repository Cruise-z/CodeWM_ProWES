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

Snake::Snake() : current_direction_(Direction::RIGHT) {
  // Initialize snake with a default body consisting of 3 segments
  body_.push_back(Position(0, 0));
  body_.push_back(Position(-1, 0));
  body_.push_back(Position(-2, 0));
}

void Snake::Move(Direction direction) {
  // Prevent 180-degree turns
  if ((direction == Direction::UP && current_direction_ == Direction::DOWN) ||
      (direction == Direction::DOWN && current_direction_ == Direction::UP) ||
      (direction == Direction::LEFT && current_direction_ == Direction::RIGHT) ||
      (direction == Direction::RIGHT && current_direction_ == Direction::LEFT)) {
    return;
  }

  current_direction_ = direction;

  // Calculate new head position based on direction
  Position new_head = body_.front();
  switch (direction) {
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

  // Insert new head at beginning of body
  body_.insert(body_.begin(), new_head);
  
  // Remove tail segment (unless growing)
  body_.pop_back();
}

void Snake::Grow() {
  // Add a new segment at the tail position
  if (!body_.empty()) {
    Position tail = body_.back();
    body_.push_back(tail);
  }
}

Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return Position(0, 0);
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
    if (body_[i].x == head.x && body_[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}