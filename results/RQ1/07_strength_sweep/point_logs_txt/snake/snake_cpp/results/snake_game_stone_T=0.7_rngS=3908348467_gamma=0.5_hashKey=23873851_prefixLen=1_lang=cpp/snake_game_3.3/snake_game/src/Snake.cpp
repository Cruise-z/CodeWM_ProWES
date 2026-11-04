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
  // Initialize snake with a default body containing one segment at position (0,0)
  body_.push_back({0, 0});
}

void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  Position head = body_.front();
  
  // Calculate new head position based on direction
  Position new_head;
  switch (direction_) {
    case Direction::UP:
      new_head = {head.first - 1, head.second};
      break;
    case Direction::DOWN:
      new_head = {head.first + 1, head.second};
      break;
    case Direction::LEFT:
      new_head = {head.first, head.second - 1};
      break;
    case Direction::RIGHT:
      new_head = {head.first, head.second + 1};
      break;
  }
  
  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), new_head);
  
  // Remove the tail (last segment)
  body_.pop_back();
}

void Snake::grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the position of the last segment (tail)
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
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