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
  // Initialize snake with one segment at position (0, 0)
  body_.push_back({0, 0});
}

void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Get the current head position
  auto head = body_.front();

  // Calculate new head position based on direction
  switch (direction_) {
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

  // Insert new head at the beginning
  body_.insert(body_.begin(), head);
  
  // Remove the tail (last segment)
  body_.pop_back();
}

void Snake::grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the position of the last segment (tail)
  auto tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

void Snake::set_position(std::pair<int, int> position) {
  if (body_.empty()) {
    body_.push_back(position);
  } else {
    body_.front() = position;
  }
}

std::vector<std::pair<int, int>> Snake::get_body() const {
  return body_;
}