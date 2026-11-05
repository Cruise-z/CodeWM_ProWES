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

Snake::Snake() : direction_(Direction::kRight) {
  // Initialize snake with a single segment at position (5,5)
  segments_.push_back(Point(5, 5));
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Point head = segments_.front();
  switch (direction) {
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
  
  // Insert new head position at the beginning of segments
  segments_.insert(segments_.begin(), head);
  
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
  return segments_.front();
}

void Snake::SetPosition(const Point& position) {
  // Clear existing segments and set new head position
  segments_.clear();
  segments_.push_back(position);
}

std::vector<Point> Snake::GetSegments() const {
  return segments_;
}

bool Snake::CheckSelfCollision() const {
  // Get the head position
  Point head = segments_.front();
  
  // Check if head collides with any other segment (excluding the head itself)
  auto head_it = segments_.begin();
  ++head_it; // Skip the head
  
  return std::find(head_it, segments_.end(), head) != segments_.end();
}