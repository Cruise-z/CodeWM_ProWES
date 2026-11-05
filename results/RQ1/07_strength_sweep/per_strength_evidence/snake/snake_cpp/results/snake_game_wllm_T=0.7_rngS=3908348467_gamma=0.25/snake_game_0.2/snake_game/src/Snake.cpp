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

Snake::Snake() : direction_(Direction::kRight) {
  // Initialize snake with a default body containing one segment at position (0,0)
  body_.push_back({0, 0});
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = body_.front();
  switch (direction) {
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
  
  // Remove the tail segment (unless we're growing)
  body_.pop_back();
}

void Snake::Grow() {
  // Get the position of the last segment (tail)
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

void Snake::SetPosition(const Position& position) {
  // Clear existing body and set new head position
  body_.clear();
  body_.push_back(position);
}

Position Snake::GetHeadPosition() const {
  // Return the position of the first segment (head)
  return body_.front();
}

size_t Snake::GetLength() const {
  // Return the number of segments in the body
  return body_.size();
}

bool Snake::CheckSelfCollision() const {
  // Get the head position
  Position head = GetHeadPosition();
  
  // Check if head position matches any other segment position
  auto it = std::find_if(body_.begin() + 1, body_.end(),
                         [&head](const Position& pos) { return pos == head; });
  
  // Return true if a match was found (collision detected)
  return (it != body_.end());
}