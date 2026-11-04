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

Snake::Snake() : body_{{10, 10}}, direction_(Direction::kRight) {
  // Initialize snake with one segment at center of map (default 20x20)
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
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
  
  // Add new head position to front of body
  body_.insert(body_.begin(), new_head);
  
  // Remove tail segment (unless snake grows)
  // This is handled by Grow() method when food is consumed
}

void Snake::Grow() {
  // Growing means we don't remove the tail segment in Move()
  // So no action needed here, just let the next Move() call add a new head
  // and not remove the old tail
}

void Snake::SetPosition(const Position& position) {
  body_.clear();
  body_.push_back(position);
}

Position Snake::GetHeadPosition() const {
  return body_.empty() ? Position(0, 0) : body_.front();
}

std::vector<Position> Snake::GetBody() const {
  return body_;
}

size_t Snake::GetLength() const {
  return body_.size();
}