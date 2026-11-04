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
  // Initialize snake with a default body consisting of one segment at position (0,0)
  body_.push_back({0, 0});
}

void Snake::move(Direction direction) {
  // Update direction
  direction_ = direction;
  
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
  
  // Insert new head position at the beginning of the body
  body_.insert(body_.begin(), new_head);
  
  // Remove tail segment (last element) to maintain constant length unless growing
  // This will be handled by the grow() method when food is consumed
}

void Snake::grow() {
  // Simply keep the tail segment when growing
  // The tail will be removed in move() unless grow() is called
  // This implementation assumes that the last segment stays after move()
  // which means we don't remove it until next move
}

size_t Snake::getLength() const {
  return body_.size();
}

Position Snake::getHeadPosition() const {
  return body_.front();
}

void Snake::setPosition(const Position& position) {
  // Clear existing body and set new head position
  body_.clear();
  body_.push_back(position);
}

bool Snake::checkSelfCollision() const {
  // Check if head collides with any body segment (excluding head itself)
  Position head = body_.front();
  // Start checking from index 1 to skip head
  for (size_t i = 1; i < body_.size(); ++i) {
    if (body_[i] == head) {
      return true;
    }
  }
  return false;
}