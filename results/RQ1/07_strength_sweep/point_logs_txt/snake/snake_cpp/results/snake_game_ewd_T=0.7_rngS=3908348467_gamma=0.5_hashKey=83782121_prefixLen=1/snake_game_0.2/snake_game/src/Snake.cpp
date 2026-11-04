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
    : direction_(Direction::kRight),
      head_position_({0, 0}) {
  // Initialize snake with a single segment at the origin
  body_.push_back(head_position_);
}

void Snake::Move() {
  // Calculate new head position based on current direction
  Point new_head = head_position_;
  switch (direction_) {
    case Direction::kUp:
      new_head.second -= 1;
      break;
    case Direction::kDown:
      new_head.second += 1;
      break;
    case Direction::kLeft:
      new_head.first -= 1;
      break;
    case Direction::kRight:
      new_head.first += 1;
      break;
  }

  // Update head position
  head_position_ = new_head;
  
  // Add new head to body
  body_.insert(body_.begin(), head_position_);
  
  // Remove tail segment (unless snake is growing)
  if (body_.size() > 1) {
    body_.pop_back();
  }
}

void Snake::Grow() {
  // Add a new segment at the tail position
  if (!body_.empty()) {
    body_.push_back(body_.back());
  }
}

void Snake::SetPosition(const Point& position) {
  head_position_ = position;
  body_.clear();
  body_.push_back(head_position_);
}

Point Snake::GetPosition() const {
  return head_position_;
}

std::vector<Point> Snake::GetBody() const {
  return body_;
}

void Snake::SetDirection(Direction direction) {
  direction_ = direction;
}

Direction Snake::GetDirection() const {
  return direction_;
}