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

Snake::Snake(std::pair<int, int> head_position)
    : current_direction_(Direction::RIGHT) {
  segments_.push_back(head_position);
}

void Snake::move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on direction
  auto head = segments_.front();
  switch (direction) {
    case Direction::UP:
      head.second -= 1;
      break;
    case Direction::DOWN:
      head.second += 1;
      break;
    case Direction::LEFT:
      head.first -= 1;
      break;
    case Direction::RIGHT:
      head.first += 1;
      break;
  }
  
  // Add new head position to front
  segments_.insert(segments_.begin(), head);
}

void Snake::grow() {
  // Grow by keeping the tail segment (don't remove last element)
  // This effectively increases the snake length by one segment
}

std::pair<int, int> Snake::get_head() const {
  return segments_.front();
}

size_t Snake::get_length() const {
  return segments_.size();
}