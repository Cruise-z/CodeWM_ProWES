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
#include "Map.h"
#include <algorithm>

Snake::Snake()
    : body_{{10, 10}},  // Start with one segment at center
      direction_(Direction::kRight) {}

void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Get the current head position
  Map::Position head = body_.front();

  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::kUp:
      head.y--;
      break;
    case Direction::kDown:
      head.y++;
      break;
    case Direction::kLeft:
      head.x--;
      break;
    case Direction::kRight:
      head.x++;
      break;
  }

  // Add new head position
  body_.insert(body_.begin(), head);
  
  // Remove tail (unless we're growing)
  body_.pop_back();
}

void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the current tail position
  Map::Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

void Snake::SetDirection(Direction direction) {
  // Prevent 180-degree turns
  if ((direction_ == Direction::kUp && direction == Direction::kDown) ||
      (direction_ == Direction::kDown && direction == Direction::kUp) ||
      (direction_ == Direction::kLeft && direction == Direction::kRight) ||
      (direction_ == Direction::kRight && direction == Direction::kLeft)) {
    return;
  }
  
  direction_ = direction;
}

Snake::Direction Snake::GetDirection() const {
  return direction_;
}

const std::vector<Map::Position>& Snake::GetBody() const {
  return body_;
}

void Snake::SetHeadPosition(const Map::Position& position) {
  if (!body_.empty()) {
    body_.front() = position;
  }
}

Map::Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}