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

Snake::Snake(const Point& start_position)
    : segments_({start_position}), direction_(1) {}  // Start moving right

void Snake::Move() {
  if (segments_.empty()) return;
  
  // Get the current head position
  Point head = segments_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case 0:  // Up
      head.y -= 1;
      break;
    case 1:  // Right
      head.x += 1;
      break;
    case 2:  // Down
      head.y += 1;
      break;
    case 3:  // Left
      head.x -= 1;
      break;
  }
  
  // Insert new head at the beginning
  segments_.insert(segments_.begin(), head);
  
  // Remove tail (last segment)
  segments_.pop_back();
}

void Snake::Grow() {
  if (segments_.empty()) return;
  
  // Get the current tail position
  Point tail = segments_.back();
  
  // Add new segment at the tail position
  segments_.push_back(tail);
}

size_t Snake::GetLength() const {
  return segments_.size();
}

Point Snake::GetHead() const {
  if (segments_.empty()) {
    return Point{0, 0};  // Return default point if empty
  }
  return segments_.front();
}

std::vector<Point> Snake::GetSegments() const {
  return segments_;
}