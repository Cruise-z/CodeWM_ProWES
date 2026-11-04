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

Snake::Snake() : direction_(Direction::RIGHT) {
  // Initialize snake with a single segment at the center
  segments_.push_back(Position(5, 5));
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on direction
  Position new_head = segments_.front();
  switch (direction_) {
    case Direction::UP:
      new_head.y--;
      break;
    case Direction::DOWN:
      new_head.y++;
      break;
    case Direction::LEFT:
      new_head.x--;
      break;
    case Direction::RIGHT:
      new_head.x++;
      break;
  }
  
  // Add new head position
  segments_.insert(segments_.begin(), new_head);
  
  // Remove tail segment (unless growing)
  segments_.pop_back();
}

void Snake::Grow() {
  // Get the position of the tail segment
  Position tail = segments_.back();
  
  // Add a new segment at the tail position
  segments_.push_back(tail);
}

Position Snake::GetHead() const {
  return segments_.empty() ? Position(0, 0) : segments_.front();
}

std::vector<Position> Snake::GetSegments() const {
  return segments_;
}

void Snake::SetPosition(const Position& pos) {
  if (!segments_.empty()) {
    segments_.front() = pos;
  }
}

bool Snake::CheckSelfCollision() const {
  if (segments_.size() < 2) {
    return false;
  }
  
  Position head = segments_.front();
  // Check if head collides with any other segment
  return std::any_of(segments_.begin() + 1, segments_.end(),
                     [&head](const Position& segment) {
                       return segment.x == head.x && segment.y == head.y;
                     });
}