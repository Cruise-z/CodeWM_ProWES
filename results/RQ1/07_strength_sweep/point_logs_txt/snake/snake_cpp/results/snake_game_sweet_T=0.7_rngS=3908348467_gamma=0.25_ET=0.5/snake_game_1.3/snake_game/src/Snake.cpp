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
#include <iostream>

// Define static constants
const Position Snake::kDefaultPosition = {0, 0};
const Direction Snake::kDefaultDirection = Direction::kRight;

Snake::Snake()
    : body_{kDefaultPosition},
      direction_(kDefaultDirection) {}

void Snake::Move() {
  // Calculate new head position based on current direction
  Position new_head = body_.front();
  switch (direction_) {
    case Direction::kUp:
      new_head.y -= 1;
      break;
    case Direction::kDown:
      new_head.y += 1;
      break;
    case Direction::kLeft:
      new_head.x -= 1;
      break;
    case Direction::kRight:
      new_head.x += 1;
      break;
  }

  // Add new head position to the front of the body
  body_.insert(body_.begin(), new_head);
  
  // Remove the last segment (tail) to simulate movement
  body_.pop_back();
}

void Snake::Grow() {
  // Add a new segment at the end of the body (tail)
  // We add a segment at the same position as the current tail
  // This effectively increases the snake's length
  if (!body_.empty()) {
    body_.push_back(body_.back());
  }
}

Position Snake::GetHeadPosition() const {
  return body_.front();
}

void Snake::SetHeadPosition(const Position& pos) {
  if (!body_.empty()) {
    body_.front() = pos;
  }
}

void Snake::ChangeDirection(Direction direction) {
  // Prevent 180-degree turns (can't go opposite direction)
  if ((direction == Direction::kUp && direction_ != Direction::kDown) ||
      (direction == Direction::kDown && direction_ != Direction::kUp) ||
      (direction == Direction::kLeft && direction_ != Direction::kRight) ||
      (direction == Direction::kRight && direction_ != Direction::kLeft)) {
    direction_ = direction;
  }
}

Direction Snake::GetDirection() const {
  return direction_;
}

std::vector<Position> Snake::GetBody() const {
  return body_;
}