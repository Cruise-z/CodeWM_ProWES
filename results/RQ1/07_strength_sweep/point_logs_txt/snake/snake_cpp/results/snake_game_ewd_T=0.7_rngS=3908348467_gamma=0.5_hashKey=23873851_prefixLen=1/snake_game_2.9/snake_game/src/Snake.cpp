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

Snake::Snake() 
    : body_({{0, 0}}),  // Initialize snake at position (0, 0)
      direction_(1) {   // Start moving right
}

void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Get current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case 0:  // Up
      head.second -= 1;
      break;
    case 1:  // Right
      head.first += 1;
      break;
    case 2:  // Down
      head.second += 1;
      break;
    case 3:  // Left
      head.first -= 1;
      break;
    default:
      throw std::runtime_error("Invalid snake direction");
  }
  
  // Insert new head position at front
  body_.insert(body_.begin(), head);
  
  // Remove tail segment (last element)
  body_.pop_back();
}

void Snake::grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get current tail position
  auto tail = body_.back();
  
  // Add new segment at tail position
  body_.push_back(tail);
}

void Snake::set_position(const std::pair<int, int>& pos) {
  if (body_.empty()) {
    body_.push_back(pos);
  } else {
    body_.front() = pos;
  }
}

std::pair<int, int> Snake::get_position() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

int Snake::get_length() const {
  return static_cast<int>(body_.size());
}