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
#include <cassert>

Snake::Snake()
    : direction_(Direction::RIGHT),
      head_position_(10, 10) {
  // Initialize snake with a single segment at the head position
  body_.push_back(head_position_);
}

void Snake::Move() {
  // Save current head position before updating
  Point old_head = head_position_;
  
  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::UP:
      head_position_.y--;
      break;
    case Direction::DOWN:
      head_position_.y++;
      break;
    case Direction::LEFT:
      head_position_.x--;
      break;
    case Direction::RIGHT:
      head_position_.x++;
      break;
  }
  
  // Add new head position to body
  body_.insert(body_.begin(), head_position_);
  
  // Remove tail segment (unless snake is growing)
  if (body_.size() > 1) {
    body_.pop_back();
  }
}

void Snake::Grow() {
  // Add a new segment at the tail position
  if (!body_.empty()) {
    Point tail = body_.back();
    body_.push_back(tail);
  }
}

void Snake::SetDirection(Direction direction) {
  // Prevent 180-degree turns
  if ((direction_ == Direction::UP && direction == Direction::DOWN) ||
      (direction_ == Direction::DOWN && direction == Direction::UP) ||
      (direction_ == Direction::LEFT && direction == Direction::RIGHT) ||
      (direction_ == Direction::RIGHT && direction == Direction::LEFT)) {
    return;
  }
  
  direction_ = direction;
}

Direction Snake::GetDirection() const {
  return direction_;
}

Point Snake::GetPosition() const {
  return head_position_;
}

std::vector<Point> Snake::GetBody() const {
  return body_;
}