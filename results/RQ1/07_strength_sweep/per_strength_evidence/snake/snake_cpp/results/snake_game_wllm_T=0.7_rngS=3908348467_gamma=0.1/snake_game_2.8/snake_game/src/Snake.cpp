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

Snake::Snake()
    : direction_(Direction::RIGHT),
      head_{10, 10},
      body_{{10, 10}} {
}

void Snake::Move() {
  // Save current head position before moving
  Point old_head = head_;
  
  // Update head position based on direction
  switch (direction_) {
    case Direction::UP:
      head_.y -= 1;
      break;
    case Direction::DOWN:
      head_.y += 1;
      break;
    case Direction::LEFT:
      head_.x -= 1;
      break;
    case Direction::RIGHT:
      head_.x += 1;
      break;
  }
  
  // Add new head position to body
  body_.insert(body_.begin(), head_);
  
  // Remove tail segment (unless snake is growing)
  if (!body_.empty()) {
    body_.pop_back();
  }
}

void Snake::Grow() {
  // Add a new segment at the tail position
  if (!body_.empty()) {
    body_.push_back(body_.back());
  }
}

void Snake::SetDirection(Direction direction) {
  direction_ = direction;
}

Direction Snake::GetDirection() const {
  return direction_;
}

Point Snake::GetPosition() const {
  return head_;
}

const std::vector<Point>& Snake::GetBody() const {
  return body_;
}

void Snake::SetPosition(const Point& position) {
  head_ = position;
  // Reset body to match new head position
  body_.clear();
  body_.push_back(head_);
}