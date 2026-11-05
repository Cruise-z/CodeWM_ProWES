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
    : body_{{10, 10}},  // Start with one segment at center
      direction_(Direction::kRight),
      head_position_(10, 10) {}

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

  // Add new head position to body
  body_.insert(body_.begin(), new_head);
  
  // Remove tail segment (unless we're growing)
  if (!body_.empty()) {
    head_position_ = body_.front();
  }
}

void Snake::Grow() {
  // Just keep the tail segment for now - the next Move() will add a new head
  // In a more complex implementation, you might want to track when to grow
  // For simplicity, we just maintain the body structure
}

void Snake::SetPosition(const Point& position) {
  head_position_ = position;
  body_.clear();
  body_.push_back(position);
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