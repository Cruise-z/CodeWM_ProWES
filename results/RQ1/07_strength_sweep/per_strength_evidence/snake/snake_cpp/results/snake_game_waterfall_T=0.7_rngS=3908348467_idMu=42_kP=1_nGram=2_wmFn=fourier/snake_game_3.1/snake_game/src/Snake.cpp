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
  // Initialize snake with one segment at the center of the map
  segments_.push_back(Point(10, 10));
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on direction
  Point new_head = segments_.front();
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
  
  // Insert new head at the beginning of segments
  segments_.insert(segments_.begin(), new_head);
  
  // Remove the tail segment (unless we're growing)
  segments_.pop_back();
}

void Snake::Grow() {
  // Get the position of the tail segment
  Point tail = segments_.back();
  
  // Add a new segment at the tail position
  segments_.push_back(tail);
}

Point Snake::GetHeadPosition() const {
  return segments_.empty() ? Point(0, 0) : segments_.front();
}

size_t Snake::GetSize() const {
  return segments_.size();
}

void Snake::SetPosition(const Point& position) {
  // Clear existing segments and add new head
  segments_.clear();
  segments_.push_back(position);
}