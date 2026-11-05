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

Snake::Snake() : segments_{{0, 0}} {
  // Initialize snake with one segment at origin
}

void Snake::Move(char direction) {
  if (segments_.empty()) {
    return;
  }

  // Get the head position
  auto head = segments_[0];
  
  // Calculate new head position based on direction
  switch (direction) {
    case 'U':  // Up
      head.second += 1;
      break;
    case 'D':  // Down
      head.second -= 1;
      break;
    case 'L':  // Left
      head.first -= 1;
      break;
    case 'R':  // Right
      head.first += 1;
      break;
    default:
      // Invalid direction - do nothing
      return;
  }

  // Add new head position
  segments_.insert(segments_.begin(), head);
  
  // Remove tail segment (unless growing)
  segments_.pop_back();
}

void Snake::Grow() {
  // Add a new segment at the tail position
  if (!segments_.empty()) {
    segments_.push_back(segments_.back());
  }
}

const std::vector<std::pair<int, int>>& Snake::GetPosition() const {
  return segments_;
}