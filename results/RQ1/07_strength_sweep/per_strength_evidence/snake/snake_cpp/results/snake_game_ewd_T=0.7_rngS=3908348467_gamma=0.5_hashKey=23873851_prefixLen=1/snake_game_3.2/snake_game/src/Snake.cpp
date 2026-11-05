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

Snake::Snake() 
    : body_{{5, 5}},  // Default starting position
      direction_(Direction::RIGHT) {
}

void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Get current head position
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
  
  // Add new head position
  body_.insert(body_.begin(), new_head);
  
  // Remove tail (unless we're growing)
  if (body_.size() > 1) {
    body_.pop_back();
  }
}

void Snake::grow() {
  // If snake has no body, add initial segment
  if (body_.empty()) {
    body_.push_back({5, 5});
    return;
  }
  
  // Add new segment at tail position
  Position tail = body_.back();
  body_.push_back(tail);
}

void Snake::set_position(const Position& pos) {
  if (body_.empty()) {
    body_.push_back(pos);
  } else {
    body_.front() = pos;
  }
}

Snake::Position Snake::get_head_position() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

size_t Snake::get_length() const {
  return body_.size();
}

}  // namespace snake_game