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

Snake::Snake() : position_({5, 5}), direction_(Direction::kRight) {
  // Initialize snake with default length
  segments_.reserve(kDefaultLength);
  for (int i = 0; i < kDefaultLength; ++i) {
    segments_.push_back({5 - i, 5});  // Place segments horizontally
  }
}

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

  // Update head position
  position_ = new_head;

  // Add new head to segments
  segments_.insert(segments_.begin(), position_);

  // Remove tail segment (unless growing)
  if (segments_.size() > kDefaultLength) {
    segments_.pop_back();
  }
}

void Snake::Grow() {
  // Simply add a new segment at the tail position
  // The next move will naturally extend the snake
  if (!segments_.empty()) {
    segments_.push_back(segments_.back());
  }
}

void Snake::SetPosition(const Point& position) {
  position_ = position;
  // Reset segments to match new position
  segments_.clear();
  segments_.push_back(position_);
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

const std::vector<Point>& Snake::GetSegments() const {
  return segments_;
}