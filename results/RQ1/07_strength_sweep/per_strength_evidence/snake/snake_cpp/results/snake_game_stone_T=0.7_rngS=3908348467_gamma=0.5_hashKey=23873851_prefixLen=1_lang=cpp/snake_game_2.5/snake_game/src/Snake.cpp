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

Snake::Snake() : current_direction_(Direction::RIGHT) {
  // Initialize snake with default length of 3 segments
  body_.push_back({10, 10});  // Head
  body_.push_back({9, 10});   // Body segment
  body_.push_back({8, 10});   // Tail
}

void Snake::move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on current direction
  auto head = body_.front();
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
  
  // Insert new head at front
  body_.insert(body_.begin(), head);
  
  // Remove tail (unless snake grows)
  body_.pop_back();
}

void Snake::grow() {
  // Get the position of the last segment (tail)
  auto tail = body_.back();
  
  // Add new segment at the end (same position as tail for now)
  body_.push_back(tail);
}

std::pair<int, int> Snake::get_head_position() const {
  return body_.front();
}

size_t Snake::get_length() const {
  return body_.size();
}

void Snake::set_position(std::pair<int, int> position) {
  if (!body_.empty()) {
    body_.front() = position;
  }
}