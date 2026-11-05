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

Snake::Snake(const Point& initial_head)
    : segments_{initial_head},
      current_direction_(Direction::UP) {}

void Snake::Move(Direction direction) {
  // Update the direction
  current_direction_ = direction;
  
  // Calculate new head position based on direction
  Point new_head = segments_.front();
  switch (direction) {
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
  
  // Add new head position to the front
  segments_.insert(segments_.begin(), new_head);
}

void Snake::Grow() {
  // Just add a new segment at the tail (no change to tail position)
  // This effectively increases the snake length by one
  // The last segment remains unchanged, which is the desired behavior
  // for snake growth
  segments_.push_back(segments_.back());
}

size_t Snake::GetLength() const {
  return segments_.size();
}

Point Snake::GetHead() const {
  return segments_.front();
}

std::vector<Point> Snake::GetSegments() const {
  return segments_;
}