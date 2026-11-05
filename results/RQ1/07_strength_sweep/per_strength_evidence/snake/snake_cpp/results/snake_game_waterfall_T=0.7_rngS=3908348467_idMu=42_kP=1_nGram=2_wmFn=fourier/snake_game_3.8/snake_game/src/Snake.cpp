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

// Constructor with initial position and direction
Snake::Snake(const Point& initial_position, Direction initial_direction)
    : segments_({initial_position}), direction_(initial_direction) {}

// Move the snake one step in its current direction
void Snake::Move() {
  if (segments_.empty()) {
    return;
  }

  // Get the current head position
  Point new_head = segments_.front();

  // Calculate new head position based on direction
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

  // Add new head position
  segments_.insert(segments_.begin(), new_head);
  
  // Remove the tail segment (unless we're growing)
  segments_.pop_back();
}

// Grow the snake by adding a new segment at the tail
void Snake::Grow() {
  if (segments_.empty()) {
    return;
  }
  
  // Get the tail position
  Point tail = segments_.back();
  
  // Add new segment at the tail position
  segments_.push_back(tail);
}

// Get the current head position of the snake
const Point& Snake::GetHeadPosition() const {
  static const Point empty_point(0, 0);
  if (segments_.empty()) {
    return empty_point;
  }
  return segments_.front();
}

// Get the current direction of the snake
Direction Snake::GetDirection() const {
  return direction_;
}

// Set a new direction for the snake
void Snake::SetDirection(Direction new_direction) {
  // Prevent 180-degree turns (can't go opposite direction)
  if ((new_direction == Direction::kUp && direction_ != Direction::kDown) ||
      (new_direction == Direction::kDown && direction_ != Direction::kUp) ||
      (new_direction == Direction::kLeft && direction_ != Direction::kRight) ||
      (new_direction == Direction::kRight && direction_ != Direction::kLeft)) {
    direction_ = new_direction;
  }
}