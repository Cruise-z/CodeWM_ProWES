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
    : head_position_{0, 0},
      direction_(Direction::kRight),
      body_{{0, 0}} {}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on direction
  Position new_head = head_position_;
  switch (direction_) {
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
  
  // Update head position
  head_position_ = new_head;
  
  // Add new head position to body
  body_.insert(body_.begin(), head_position_);
  
  // Remove tail segment (unless growing)
  if (body_.size() > 1) {
    body_.pop_back();
  }
}

void Snake::Grow() {
  // Add new segment at the tail position
  if (!body_.empty()) {
    body_.push_back(body_.back());
  }
}

Position Snake::GetHeadPosition() const {
  return head_position_;
}

void Snake::SetHeadPosition(Position pos) {
  head_position_ = pos;
  // Update body to reflect new head position
  if (!body_.empty()) {
    body_[0] = head_position_;
  }
}

std::vector<Position> Snake::GetBody() const {
  return body_;
}