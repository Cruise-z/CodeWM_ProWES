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

Snake::Snake(const Point& start_position, Direction direction)
    : direction_(direction) {
  segments_.push_back(start_position);
}

void Snake::Move() {
  if (segments_.empty()) {
    return;
  }

  // Get the current head position
  Point head = segments_.front();

  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::kUp:
      head.y -= 1;
      break;
    case Direction::kDown:
      head.y += 1;
      break;
    case Direction::kLeft:
      head.x -= 1;
      break;
    case Direction::kRight:
      head.x += 1;
      break;
  }

  // Add new head position
  segments_.insert(segments_.begin(), head);

  // Remove the tail (last segment)
  segments_.pop_back();
}

void Snake::Grow() {
  if (segments_.empty()) {
    return;
  }

  // Get the tail position
  Point tail = segments_.back();

  // Add a new segment at the tail position
  segments_.push_back(tail);
}

const Point& Snake::GetHeadPosition() const {
  static const Point kEmptyPoint(0, 0);
  if (segments_.empty()) {
    return kEmptyPoint;
  }
  return segments_.front();
}

Direction Snake::GetDirection() const {
  return direction_;
}

void Snake::SetDirection(Direction direction) {
  // Prevent 180-degree turns (can't go opposite direction)
  if ((direction_ == Direction::kUp && direction == Direction::kDown) ||
      (direction_ == Direction::kDown && direction == Direction::kUp) ||
      (direction_ == Direction::kLeft && direction == Direction::kRight) ||
      (direction_ == Direction::kRight && direction == Direction::kLeft)) {
    return;
  }
  
  direction_ = direction;
}