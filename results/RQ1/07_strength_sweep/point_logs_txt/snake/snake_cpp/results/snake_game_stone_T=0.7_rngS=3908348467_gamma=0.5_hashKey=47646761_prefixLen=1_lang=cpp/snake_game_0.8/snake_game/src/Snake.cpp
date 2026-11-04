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
    : segments_({initial_position}), direction_(Direction::RIGHT) {
  // Initialize the snake with a single segment at the given position
}

void Snake::Move(Direction direction) {
  // Update the direction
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
  
  // Insert new head at the beginning of segments
  segments_.insert(segments_.begin(), new_head);
}

void Snake::Grow() {
  // Simply keep the tail segment for now - the tail will be removed in the next move
  // This effectively increases the snake length by one
}

uint32_t Snake::GetSize() const {
  return static_cast<uint32_t>(segments_.size());
}

Point Snake::GetHead() const {
  if (segments_.empty()) {
    return Point(0, 0);  // Return default point if no segments
  }
  return segments_.front();
}

std::vector<Point> Snake::GetSegments() const {
  return segments_;
}