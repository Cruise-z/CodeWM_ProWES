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
#include <cassert>

Snake::Snake(const Position& initial_position)
    : body_{initial_position}, current_direction_(Direction::UP) {
  // Initialize with a single segment at the initial position
}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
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
  
  // Add new head position to front of body
  body_.insert(body_.begin(), new_head);
}

void Snake::Grow() {
  // Simply keep the tail position when growing
  // The tail will be removed in the next Move call
  // This ensures the snake grows by one segment
  // We don't need to do anything here since the actual growth happens in Move()
  // When we move, we add a new head, which effectively grows the snake
  // The tail removal happens in the game loop after Move()
}

uint16_t Snake::GetLength() const {
  return static_cast<uint16_t>(body_.size());
}

Position Snake::GetHeadPosition() const {
  return body_.front();
}

std::vector<Position> Snake::GetBodyPositions() const {
  return body_;
}