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
  position_.push_back({5, 5});
}

void Snake::Move(Direction direction) {
  // Store current head position
  auto head = position_[0];
  
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on direction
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
  
  // Insert new head position at the beginning of the vector
  position_.insert(position_.begin(), head);
  
  // Remove the tail (last segment) to simulate movement
  position_.pop_back();
}

void Snake::Grow() {
  // Get the position of the tail
  auto tail = position_.back();
  
  // Add a new segment at the tail position
  position_.push_back(tail);
}

const std::vector<std::pair<int, int>>& Snake::GetPosition() const {
  return position_;
}