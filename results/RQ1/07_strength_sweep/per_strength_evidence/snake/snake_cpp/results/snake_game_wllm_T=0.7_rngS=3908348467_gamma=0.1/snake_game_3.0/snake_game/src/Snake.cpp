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
    : body_{{10, 10}},  // Default starting position
      direction_(Direction::RIGHT),
      position_(10, 10) {
}

void Snake::Move() {
  // Calculate new head position based on direction
  Point new_head = position_;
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

  // Add new head position to body
  body_.insert(body_.begin(), new_head);
  
  // Remove tail segment (unless growing)
  if (body_.size() > 1) {
    body_.pop_back();
  }
  
  // Update position to new head
  position_ = new_head;
}

void Snake::Grow() {
  // Add a new segment at the tail position
  if (!body_.empty()) {
    body_.push_back(body_.back());
  }
}

void Snake::SetPosition(const Point& position) {
  position_ = position;
  // Update body to match new head position
  if (!body_.empty()) {
    body_[0] = position_;
  }
}

Point Snake::GetPosition() const {
  return position_;
}

Direction Snake::GetDirection() const {
  return direction_;
}

void Snake::SetDirection(Direction direction) {
  direction_ = direction;
}

const std::vector<Point>& Snake::GetBody() const {
  return body_;
}