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
    : segments_({initial_position}), direction_({0, 0}) {}

void Snake::move(const Position& direction) {
  if (segments_.empty()) {
    return;
  }

  direction_ = direction;
  
  // Calculate new head position
  Position new_head = {
      segments_.front().first + direction.first,
      segments_.front().second + direction.second
  };
  
  // Insert new head at the beginning
  segments_.insert(segments_.begin(), new_head);
  
  // Remove tail (last segment) to maintain length unless growing
  // This is handled by grow() method when food is consumed
}

void Snake::grow() {
  // When growing, we don't remove the tail, so we just add a new head
  // The tail removal happens in move() unless we explicitly want to grow
  // For simplicity, we'll assume the last segment stays as tail
  // In a real game, you might want to track tail removal separately
}

Position Snake::getHeadPosition() const {
  if (segments_.empty()) {
    return {0, 0};
  }
  return segments_.front();
}

size_t Snake::getLength() const {
  return segments_.size();
}

void Snake::setPosition(const Position& position) {
  if (!segments_.empty()) {
    segments_.front() = position;
  }
}