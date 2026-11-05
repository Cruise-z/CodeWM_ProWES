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

Snake::Snake(std::pair<int, int> initial_position)
    : current_direction_(Direction::RIGHT) {
  body_.push_back(initial_position);
}

void Snake::move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Get current head position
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
  
  // Add new head position
  body_.insert(body_.begin(), head);
  
  // Remove tail (unless snake grows)
  body_.pop_back();
}

void Snake::grow() {
  // Get current tail position
  auto tail = body_.back();
  
  // Add new segment at tail position
  body_.push_back(tail);
}

int Snake::getLength() const {
  return static_cast<int>(body_.size());
}

std::pair<int, int> Snake::getHeadPosition() const {
  if (body_.empty()) {
    throw std::runtime_error("Snake has no body segments");
  }
  return body_.front();
}

std::vector<std::pair<int, int>> Snake::getPositions() const {
  return body_;
}