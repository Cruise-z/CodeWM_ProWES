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

namespace snake_game {

Snake::Snake()
    : body_({Point(10, 10)}),  // Start with one segment at center
      direction_(1) {           // Start moving right
}

void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Save current head position
  Point old_head = body_.front();
  
  // Calculate new head position based on direction
  Point new_head = old_head;
  switch (direction_) {
    case 1:  // Right
      new_head.x += 1;
      break;
    case -1: // Left
      new_head.x -= 1;
      break;
    case 2:  // Down
      new_head.y += 1;
      break;
    case -2: // Up
      new_head.y -= 1;
      break;
  }
  
  // Insert new head at front
  body_.insert(body_.begin(), new_head);
  
  // Remove tail (unless we're growing)
  body_.pop_back();
}

void Snake::grow() {
  if (body_.empty()) {
    return;
  }
  
  // Add new segment at tail position
  Point tail = body_.back();
  body_.push_back(tail);
}

void Snake::set_position(const Point& pos) {
  if (!body_.empty()) {
    body_.front() = pos;
  }
}

Point Snake::get_head_position() const {
  if (body_.empty()) {
    return Point(0, 0);
  }
  return body_.front();
}

size_t Snake::get_length() const {
  return body_.size();
}

}  // namespace snake_game