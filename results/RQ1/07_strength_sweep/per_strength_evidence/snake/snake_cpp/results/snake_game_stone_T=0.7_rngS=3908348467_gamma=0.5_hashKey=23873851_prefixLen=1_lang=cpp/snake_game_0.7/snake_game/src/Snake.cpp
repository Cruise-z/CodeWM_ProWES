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

Snake::Snake(const Point& head) : direction_(Direction::UP) {
  segments_.push_back(head);
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Point new_head = segments_.front();
  switch (direction_) {
    case Direction::UP:
      new_head.y -= 1;
      break;
    case Direction::DOWN:
      new_head.y += 1;
      break;
    case Direction::LEFT:
      new_head.x -= 1;
      break;
    case Direction::RIGHT:
      new_head.x += 1;
      break;
  }
  
  // Add new head position to front of segments
  segments_.insert(segments_.begin(), new_head);
  
  // Remove tail segment (unless we're growing)
  segments_.pop_back();
}

void Snake::Grow() {
  // Add a new segment at the tail position
  if (!segments_.empty()) {
    segments_.push_back(segments_.back());
  }
}

size_t Snake::GetLength() const {
  return segments_.size();
}

Point Snake::GetHead() const {
  if (segments_.empty()) {
    return Point(0, 0);
  }
  return segments_.front();
}

Point Snake::GetTail() const {
  if (segments_.empty()) {
    return Point(0, 0);
  }
  return segments_.back();
}

bool Snake::IsCollidingWithSelf() const {
  if (segments_.size() < 2) {
    return false;
  }
  
  // Check if head collides with any other segment
  Point head = segments_.front();
  for (size_t i = 1; i < segments_.size(); ++i) {
    if (head.x == segments_[i].x && head.y == segments_[i].y) {
      return true;
    }
  }
  
  return false;
}