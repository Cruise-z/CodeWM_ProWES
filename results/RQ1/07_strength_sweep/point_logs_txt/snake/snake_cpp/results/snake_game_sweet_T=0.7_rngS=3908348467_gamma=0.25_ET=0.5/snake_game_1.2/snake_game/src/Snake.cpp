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
#include <stdexcept>

Snake::Snake() : position_{{0, 0}} {}

void Snake::Move(Direction direction) {
  if (position_.empty()) {
    return;
  }

  // Get the head position
  auto head = position_.front();
  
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
  
  // Add new head position
  position_.insert(position_.begin(), head);
  
  // Remove tail (unless growing)
  position_.pop_back();
}

void Snake::Grow() {
  // If snake has no segments, add one at origin
  if (position_.empty()) {
    position_.push_back({0, 0});
    return;
  }
  
  // Add new segment at the tail position (same as last segment)
  position_.push_back(position_.back());
}

const std::vector<std::pair<int, int>>& Snake::GetPosition() const {
  return position_;
}

void Snake::SetPosition(const std::vector<std::pair<int, int>>& position) {
  position_ = position;
}