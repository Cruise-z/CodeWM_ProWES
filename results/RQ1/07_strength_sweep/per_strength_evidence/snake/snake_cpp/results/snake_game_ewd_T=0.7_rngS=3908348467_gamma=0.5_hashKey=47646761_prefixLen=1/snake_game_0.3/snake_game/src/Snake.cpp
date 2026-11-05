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
#include <stdexcept>

Snake::Snake(const Point& initial_position)
    : direction_(Direction::kRight), segments_{initial_position} {}

void Snake::Move() {
  if (segments_.empty()) {
    return;
  }

  // Save the current head position
  Point old_head = segments_.front();

  // Calculate new head position based on direction
  Point new_head = old_head;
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

  // Add new head position to the front
  segments_.insert(segments_.begin(), new_head);

  // Remove the tail segment (unless growing)
  segments_.pop_back();
}

void Snake::Grow() {
  if (segments_.empty()) {
    return;
  }

  // Get the position of the last segment (tail)
  Point tail = segments_.back();

  // Add a new segment at the tail position
  segments_.push_back(tail);
}

void Snake::SetDirection(Direction direction) {
  // Prevent 180-degree turns
  if ((direction == Direction::kUp && direction_ == Direction::kDown) ||
      (direction == Direction::kDown && direction_ == Direction::kUp) ||
      (direction == Direction::kLeft && direction_ == Direction::kRight) ||
      (direction == Direction::kRight && direction_ == Direction::kLeft)) {
    return;
  }

  direction_ = direction;
}

Direction Snake::GetDirection() const {
  return direction_;
}

Point Snake::GetHeadPosition() const {
  if (segments_.empty()) {
    return Point{0, 0};
  }
  return segments_.front();
}

std::vector<Point> Snake::GetSegments() const {
  return segments_;
}

bool Snake::HasCollisionWithSelf() const {
  if (segments_.size() < 2) {
    return false;
  }

  Point head = segments_.front();
  // Check if head collides with any other segment (excluding the head itself)
  for (size_t i = 1; i < segments_.size(); ++i) {
    if (head == segments_[i]) {
      return true;
    }
  }
  return false;
}

bool Snake::IsPositionOccupied(const Point& position) const {
  return std::find(segments_.begin(), segments_.end(), position) != segments_.end();
}