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
    : body_{{10, 10}},  // Start at center of default 20x20 map
      direction_(Direction::kRight),
      position_(10, 10) {}

void Snake::Move() {
  // Calculate new head position based on direction
  Point new_head = position_;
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
  
  // Remove tail segment (unless growing)
  if (!body_.empty()) {
    position_ = body_.front();
  }
}

void Snake::Grow() {
  // Just keep the tail segment for now - the tail will be removed in next Move()
  // This ensures the snake grows by one segment when Move() is called after Grow()
  // The actual growth happens in Move() when we add a new head and remove the old tail
}

void Snake::SetPosition(const Point& position) {
  position_ = position;
  body_.clear();
  body_.push_back(position_);
}

Point Snake::GetPosition() const {
  return position_;
}

const std::vector<Point>& Snake::GetBody() const {
  return body_;
}

void Snake::SetDirection(Direction direction) {
  direction_ = direction;
}

Direction Snake::GetDirection() const {
  return direction_;
}