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

Snake::Snake() : body_{{0, 0}}, direction_(Direction::RIGHT) {
  // Initialize snake with one segment at origin, facing right
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = body_.front();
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
  
  // Insert new head position at beginning of body
  body_.insert(body_.begin(), new_head);
}

void Snake::Grow() {
  // In a real implementation, this might add a new segment at the tail
  // For now, just ensure the snake maintains its current size
  // This method could be extended to grow when food is consumed
}

Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    throw std::runtime_error("Snake has no body segments");
  }
  return body_.front();
}

void Snake::SetHeadPosition(const Position& position) {
  if (body_.empty()) {
    throw std::runtime_error("Cannot set head position of empty snake");
  }
  body_.front() = position;
}

const std::vector<Position>& Snake::GetBody() const {
  return body_;
}