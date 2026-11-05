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

Snake::Snake() : direction_(Direction::RIGHT) {
  // Initialize snake with a default body containing one segment at position (0, 0)
  body_.push_back({0, 0});
}

void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Save current head position
  Position head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::UP:
      head.first -= 1;
      break;
    case Direction::DOWN:
      head.first += 1;
      break;
    case Direction::LEFT:
      head.second -= 1;
      break;
    case Direction::RIGHT:
      head.second += 1;
      break;
  }
  
  // Add new head position
  body_.insert(body_.begin(), head);
  
  // Remove tail segment to maintain snake length (unless it grows)
  // Note: In a full implementation, this would only happen if snake didn't grow
  // For now, we assume snake shrinks unless explicitly grown
  if (!body_.empty()) {
    body_.pop_back();
  }
}

void Snake::grow() {
  // Add a new segment at the tail (same position as last segment)
  if (!body_.empty()) {
    body_.push_back(body_.back());
  } else {
    // Handle case where snake is empty (shouldn't normally happen)
    body_.push_back({0, 0});
  }
}

void Snake::set_position(const Position& pos) {
  if (body_.empty()) {
    body_.push_back(pos);
  } else {
    body_.front() = pos;
  }
}

Position Snake::get_position() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

size_t Snake::get_length() const {
  return body_.size();
}