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

Snake::Snake() : body_{{0, 0}}, current_direction_(Direction::RIGHT) {
  // Initialize snake with one segment at origin
}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on current direction
  auto head = body_[0];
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
  
  // Insert new head position at beginning of body
  body_.insert(body_.begin(), head);
}

void Snake::Grow() {
  // Simply keep the tail segment (no removal) to make snake longer
  // In a full implementation, we might want to preserve the tail
  // for proper movement behavior, but for now we just extend the body
  // by keeping the last segment in place when moving
  // This effectively increases the length when next moved
}

std::pair<int, int> Snake::GetHeadPosition() const {
  if (body_.empty()) {
    throw std::runtime_error("Snake has no body segments");
  }
  return body_[0];
}

std::vector<std::pair<int, int>> Snake::GetBodySegments() const {
  return body_;
}