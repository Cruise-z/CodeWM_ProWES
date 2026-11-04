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
    : segments_{{initial_position}}, direction_{0, 0} {}

void Snake::move(const Position& direction) {
  // Store current head position
  Position head = segments_.front();
  
  // Calculate new head position based on direction
  Position new_head = {head.first + direction.first, head.second + direction.second};
  
  // Insert new head at the beginning of segments
  segments_.insert(segments_.begin(), new_head);
  
  // Update direction
  direction_ = direction;
}

void Snake::grow() {
  // Get the last segment (tail)
  Position tail = segments_.back();
  
  // Add a new segment at the tail position
  segments_.push_back(tail);
}

Position Snake::getHeadPosition() const {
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