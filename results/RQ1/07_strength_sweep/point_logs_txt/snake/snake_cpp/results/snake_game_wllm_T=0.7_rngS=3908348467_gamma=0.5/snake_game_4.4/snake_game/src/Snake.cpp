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
#include <stdexcept>

Snake::Snake(const Position& initial_position)
    : body_{initial_position}, current_direction_(Direction::RIGHT) {}

void Snake::move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = body_.front();
  switch (direction) {
    case Direction::UP:
      new_head.y -= 1;
      break;
    case Direction::DOWN:
      new_head.y += 1;
      break;
    case Direction::LEFT:
      new_head.x -= 1;
      break;
    case Direction::RIGHT:
      new_head.x += 1;
      break;
  }
  
  // Add new head position to front
  body_.insert(body_.begin(), new_head);
  
  // Remove tail since we moved
  body_.pop_back();
}

void Snake::grow() {
  // Get the tail position
  Position tail = body_.back();
  
  // Add new segment at the tail
  body_.push_back(tail);
}

std::size_t Snake::get_length() const {
  return body_.size();
}

Position Snake::get_head() const {
  return body_.front();
}

std::vector<Position> Snake::get_body() const {
  return body_;
}