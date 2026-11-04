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
    : segments_({initial_position}), direction_(Direction::UP) {}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on direction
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
  // Simply do nothing as the tail will be removed in the next move
  // This ensures that when Move() is called, the snake grows by one segment
  // The actual removal of tail happens in the game loop when updating state
}

uint32_t Snake::GetSize() const {
  return static_cast<uint32_t>(segments_.size());
}

Point Snake::GetHead() const {
  return segments_.empty() ? Point(0, 0) : segments_.front();
}

std::vector<Point> Snake::GetSegments() const {
  return segments_;
}