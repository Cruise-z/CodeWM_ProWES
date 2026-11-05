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
  // Initialize snake with a single segment at position (0, 0)
  body_.push_back({0, 0});
}

void Snake::move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Get current head position
  Position head = body_.front();
  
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
  
  // Insert new head position at the beginning of the body
  body_.insert(body_.begin(), head);
  
  // Remove tail segment (unless growing)
  body_.pop_back();
}

void Snake::grow() {
  // Get current tail position
  Position tail = body_.back();
  
  // Add new segment at the end (tail position)
  body_.push_back(tail);
}

int Snake::getLength() const {
  return static_cast<int>(body_.size());
}

Position Snake::getHeadPosition() const {
  if (body_.empty()) {
    throw std::runtime_error("Snake has no body segments");
  }
  return body_.front();
}

void Snake::setPosition(Position position) {
  if (body_.empty()) {
    body_.push_back(position);
  } else {
    body_.front() = position;
  }
}