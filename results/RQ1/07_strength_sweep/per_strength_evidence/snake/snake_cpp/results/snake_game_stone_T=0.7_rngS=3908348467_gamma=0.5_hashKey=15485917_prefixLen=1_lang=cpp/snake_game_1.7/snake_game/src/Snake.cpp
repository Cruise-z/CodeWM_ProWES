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

Snake::Snake(const Point& initial_position)
    : segments_({initial_position}), direction_(2) {}  // Start moving right

void Snake::Move() {
  if (segments_.empty()) {
    return;
  }

  // Get the current head position
  Point head = segments_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case 1:  // Up
      head.y -= 1;
      break;
    case 2:  // Right
      head.x += 1;
      break;
    case 3:  // Down
      head.y += 1;
      break;
    case 4:  // Left
      head.x -= 1;
      break;
  }
  
  // Add new head position
  segments_.insert(segments_.begin(), head);
  
  // Remove tail (unless we just grew)
  segments_.pop_back();
}

void Snake::Grow() {
  // Get the current tail position
  Point tail = segments_.back();
  
  // Add a new segment at the tail position
  segments_.push_back(tail);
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

std::vector<Point> Snake::GetSegments() const {
  return segments_;
}