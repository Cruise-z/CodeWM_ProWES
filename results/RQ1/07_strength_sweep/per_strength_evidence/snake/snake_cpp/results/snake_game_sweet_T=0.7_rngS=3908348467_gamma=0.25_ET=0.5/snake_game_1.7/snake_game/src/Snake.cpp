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
      segments_{{0, 0}} {}

void Snake::Move() {
  // Calculate new head position based on current direction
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
  
  // Add new head position to segments
  segments_.insert(segments_.begin(), head_position_);
  
  // Remove tail segment (unless growing)
  if (segments_.size() > 1) {
    segments_.pop_back();
  }
}

void Snake::Grow() {
  // Add a new segment at the tail position
  if (!segments_.empty()) {
    segments_.push_back(segments_.back());
  }
}

Position Snake::GetHeadPosition() const {
  return head_position_;
}

void Snake::SetHeadPosition(const Position& pos) {
  head_position_ = pos;
}

Direction Snake::GetDirection() const {
  return direction_;
}

void Snake::SetDirection(Direction direction) {
  direction_ = direction;
}

std::vector<Position> Snake::GetSegments() const {
  return segments_;
}