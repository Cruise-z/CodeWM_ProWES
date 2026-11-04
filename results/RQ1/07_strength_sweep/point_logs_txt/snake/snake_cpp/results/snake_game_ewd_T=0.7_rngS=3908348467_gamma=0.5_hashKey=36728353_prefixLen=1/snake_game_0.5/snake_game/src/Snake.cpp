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

Snake::Snake(const Position& initial_position)
    : segments_({initial_position}), direction_({0, 1}) {}

void Snake::move(const Position& direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position
  Position new_head = {
      segments_.front().first + direction.first,
      segments_.front().second + direction.second
  };
  
  // Insert new head position at the beginning
  segments_.insert(segments_.begin(), new_head);
  
  // Remove tail segment (unless snake is growing)
  segments_.pop_back();
}

void Snake::grow() {
  // Add a new segment at the tail position
  if (!segments_.empty()) {
    segments_.push_back(segments_.back());
  }
}

Snake::Position Snake::getHeadPosition() const {
  return segments_.empty() ? Position{0, 0} : segments_.front();
}

size_t Snake::getLength() const {
  return segments_.size();
}

void Snake::setPosition(const Position& position) {
  if (!segments_.empty()) {
    segments_.front() = position;
  }
}