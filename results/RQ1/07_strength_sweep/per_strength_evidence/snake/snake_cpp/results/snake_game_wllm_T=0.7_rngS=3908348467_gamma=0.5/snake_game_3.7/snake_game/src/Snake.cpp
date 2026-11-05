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

Snake::Snake(const Position& initial_head_position)
    : body_{initial_head_position}, direction_(Direction::RIGHT) {}

void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  Position old_head = body_[0];
  
  // Calculate new head position based on direction
  Position new_head = old_head;
  switch (direction_) {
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
  
  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), new_head);
  
  // Remove the tail (last element)
  body_.pop_back();
}

void Snake::grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the position of the tail
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

uint16_t Snake::get_length() const {
  return static_cast<uint16_t>(body_.size());
}

Position Snake::get_head() const {
  if (body_.empty()) {
    return Position(0, 0);
  }
  return body_[0];
}

std::vector<Position> Snake::get_body() const {
  return body_;
}

void Snake::set_direction(Direction direction) {
  // Prevent 180-degree turns
  if ((direction_ == Direction::UP && direction == Direction::DOWN) ||
      (direction_ == Direction::DOWN && direction == Direction::UP) ||
      (direction_ == Direction::LEFT && direction == Direction::RIGHT) ||
      (direction_ == Direction::RIGHT && direction == Direction::LEFT)) {
    return;
  }
  
  direction_ = direction;
}

Direction Snake::get_direction() const {
  return direction_;
}