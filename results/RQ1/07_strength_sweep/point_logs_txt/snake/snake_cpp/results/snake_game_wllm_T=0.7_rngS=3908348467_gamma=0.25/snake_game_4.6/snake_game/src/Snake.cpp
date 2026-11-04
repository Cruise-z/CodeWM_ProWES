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
#include <stdexcept>

Snake::Snake() : body_({Position(0, 0)}), current_direction_(Direction::RIGHT) {
  // Initialize snake with one segment at origin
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
  
  // Insert new head position at beginning of body vector
  body_.insert(body_.begin(), new_head);
}

void Snake::Grow() {
  // Add a new segment at the end of the snake (tail)
  // The tail position is the last element in the body vector
  Position tail = body_.back();
  body_.push_back(tail);
}

Position Snake::GetHeadPosition() const {
  // Return the position of the snake's head (first element in body vector)
  return body_.front();
}

std::vector<Position> Snake::GetBodyPositions() const {
  // Return all body segment positions
  return body_;
}

bool Snake::HasCollisionWithSelf() const {
  // Check if any segment position matches the head position
  // We skip checking the head against itself (index 0 vs index 0)
  // and check the rest of the body segments
  Position head = body_.front();
  return std::any_of(body_.begin() + 1, body_.end(),
                     [&head](const Position& pos) {
                       return pos.x == head.x && pos.y == head.y;
                     });
}