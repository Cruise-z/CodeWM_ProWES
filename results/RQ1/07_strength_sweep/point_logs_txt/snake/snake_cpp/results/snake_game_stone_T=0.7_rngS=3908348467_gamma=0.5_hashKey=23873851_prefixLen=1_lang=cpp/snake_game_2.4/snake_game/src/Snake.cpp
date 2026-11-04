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

Snake::Snake() : direction_(Direction::RIGHT) {
  // Initialize snake with a default body consisting of 3 segments
  // positioned horizontally at the center of the map
  body_.push_back({10, 10});
  body_.push_back({9, 10});
  body_.push_back({8, 10});
}

void Snake::move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Save current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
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
  
  // Insert new head position at front
  body_.insert(body_.begin(), head);
  
  // Remove tail segment (since we moved)
  body_.pop_back();
}

void Snake::grow() {
  // Get the position of the last segment (tail)
  auto tail = body_.back();
  
  // Add new segment at the tail position
  body_.push_back(tail);
}

std::pair<int, int> Snake::get_head_position() const {
  return body_.front();
}

size_t Snake::get_length() const {
  return body_.size();
}

void Snake::set_position(std::pair<int, int> position) {
  // Clear existing body
  body_.clear();
  
  // Add new head position
  body_.push_back(position);
}