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

namespace snake_game {

Snake::Snake(std::pair<int, int> start_position)
    : body_({start_position}), direction_(1) {
  // Initialize snake with one segment at start position
}

void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Get current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  // Direction mapping:
  // 1 = right, -1 = left, 10 = down, -10 = up
  switch (direction_) {
    case 1:  // Right
      head.first += 1;
      break;
    case -1: // Left
      head.first -= 1;
      break;
    case 10: // Down
      head.second += 1;
      break;
    case -10: // Up
      head.second -= 1;
      break;
    default:
      throw std::invalid_argument("Invalid snake direction");
  }
  
  // Insert new head position at beginning of body
  body_.insert(body_.begin(), head);
  
  // Remove tail segment (since we moved)
  body_.pop_back();
}

void Snake::grow() {
  // Get current tail position
  auto tail = body_.back();
  
  // Add new segment at tail position (effectively extending the snake)
  body_.push_back(tail);
}

int Snake::get_length() const {
  return static_cast<int>(body_.size());
}

std::pair<int, int> Snake::get_head_position() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

}  // namespace snake_game