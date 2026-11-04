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

Snake::Snake() : direction_(Direction::kRight) {
  // Initialize snake with a single segment at the center of a default-sized map
  segments_.push_back({10, 10});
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
      head.second -= 1;
      break;
    case Direction::kDown:
      head.second += 1;
      break;
    case Direction::kLeft:
      head.first -= 1;
      break;
    case Direction::kRight:
      head.first += 1;
      break;
  }
  
  // Add new head position to front
  segments_.insert(segments_.begin(), head);
  
  // Remove tail segment (unless growing)
  segments_.pop_back();
}

void Snake::Grow() {
  // Get the current tail position
  Point tail = segments_.back();
  
  // Add new segment at the tail position
  segments_.push_back(tail);
}

void Snake::SetPosition(const Point& position) {
  if (segments_.empty()) {
    segments_.push_back(position);
  } else {
    segments_[0] = position;
  }
}

Point Snake::GetPosition() const {
  if (segments_.empty()) {
    return {0, 0};
  }
  return segments_.front();
}

const std::vector<Point>& Snake::GetSegments() const {
  return segments_;
}

void Snake::SetDirection(Direction direction) {
  direction_ = direction;
}

Direction Snake::GetDirection() const {
  return direction_;
}