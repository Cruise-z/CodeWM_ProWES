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

Snake::Snake() : current_direction_(Direction::RIGHT) {
  // Initialize snake with a single segment at the center of the map
  body_.push_back(Position(10, 10));
}

void Snake::Move(Direction direction) {
  // Store current head position
  Position head = body_.front();
  
  // Calculate new head position based on direction
  Position new_head;
  switch (direction) {
    case Direction::UP:
      new_head = Position(head.x, head.y - 1);
      break;
    case Direction::DOWN:
      new_head = Position(head.x, head.y + 1);
      break;
    case Direction::LEFT:
      new_head = Position(head.x - 1, head.y);
      break;
    case Direction::RIGHT:
      new_head = Position(head.x + 1, head.y);
      break;
  }
  
  // Add new head position to front of body
  body_.insert(body_.begin(), new_head);
  
  // Update current direction
  current_direction_ = direction;
}

void Snake::Grow() {
  // Get the last segment (tail)
  Position tail = body_.back();
  
  // Add new segment at the tail position
  body_.push_back(tail);
}

Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    throw std::runtime_error("Snake has no body segments");
  }
  return body_.front();
}

std::vector<Position> Snake::GetBody() const {
  return body_;
}