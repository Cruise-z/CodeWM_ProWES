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

Snake::Snake(const Point& head) : segments_({head}), direction_(Direction::RIGHT) {}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Get current head position
  Point head = segments_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::UP:
      head.y -= 1;
      break;
    case Direction::DOWN:
      head.y += 1;
      break;
    case Direction::LEFT:
      head.x -= 1;
      break;
    case Direction::RIGHT:
      head.x += 1;
      break;
  }
  
  // Insert new head position at the beginning
  segments_.insert(segments_.begin(), head);
}

void Snake::Grow() {
  // Simply don't remove the tail, which effectively increases the size
  // The tail removal happens in the Game loop when no food is consumed
}

size_t Snake::GetSize() const {
  return segments_.size();
}

Point Snake::GetHead() const {
  return segments_.empty() ? Point(0, 0) : segments_.front();
}

std::vector<Point> Snake::GetSegments() const {
  return segments_;
}