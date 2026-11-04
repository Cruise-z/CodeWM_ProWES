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

Snake::Snake() : direction_(Direction::kRight) {
  // Initialize snake with a single segment at position (0, 0)
  body_.push_back(Position(0, 0));
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Get current head position
  Position head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::kUp:
      head.y -= 1;
      break;
    case Direction::kDown:
      head.y += 1;
      break;
    case Direction::kLeft:
      head.x -= 1;
      break;
    case Direction::kRight:
      head.x += 1;
      break;
  }
  
  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), head);
}

void Snake::Grow() {
  // Grow the snake by adding a new segment at the tail
  // The tail position is the last element in the body vector
  if (!body_.empty()) {
    Position tail = body_.back();
    body_.push_back(tail);
  }
}

void Snake::SetPosition(const Position& position) {
  if (!body_.empty()) {
    body_[0] = position;
  }
}

Position Snake::GetPosition() const {
  if (body_.empty()) {
    return Position(0, 0);
  }
  return body_.front();
}

std::vector<Position> Snake::GetBody() const {
  return body_;
}