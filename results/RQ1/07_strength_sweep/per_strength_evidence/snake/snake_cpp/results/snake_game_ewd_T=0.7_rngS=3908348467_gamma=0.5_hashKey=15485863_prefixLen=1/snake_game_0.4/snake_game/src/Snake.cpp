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

void Snake::move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = body_[0];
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
  
  // Remove tail segment (last element) to simulate movement
  body_.pop_back();
}

void Snake::grow() {
  // Get the position of the tail segment
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

size_t Snake::getLength() const {
  return body_.size();
}

Position Snake::getHeadPosition() const {
  if (body_.empty()) {
    throw std::runtime_error("Snake has no body segments");
  }
  return body_[0];
}

void Snake::setPosition(const Position& position) {
  if (body_.empty()) {
    throw std::runtime_error("Cannot set position of empty snake");
  }
  body_[0] = position;
}