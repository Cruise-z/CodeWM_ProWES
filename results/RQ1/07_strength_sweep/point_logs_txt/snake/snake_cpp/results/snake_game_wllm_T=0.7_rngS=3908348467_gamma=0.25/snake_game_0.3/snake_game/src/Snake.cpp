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
  // Initialize snake with a default body containing one segment at position (0,0)
  body_.push_back({0, 0});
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
  
  // Insert new head position at the beginning of the body
  body_.insert(body_.begin(), head);
  
  // Remove the tail segment (last element) to simulate movement
  body_.pop_back();
}

void Snake::Grow() {
  // Get the tail position (last element in body)
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

void Snake::SetPosition(const Position& position) {
  // Clear existing body and add new head position
  body_.clear();
  body_.push_back(position);
}

Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    throw std::runtime_error("Snake has no body segments");
  }
  return body_.front();
}

size_t Snake::GetLength() const {
  return body_.size();
}

bool Snake::CheckSelfCollision() const {
  if (body_.size() < 2) {
    return false;
  }
  
  Position head = body_.front();
  
  // Check if head collides with any other body segment (excluding head itself)
  for (size_t i = 1; i < body_.size(); ++i) {
    if (head == body_[i]) {
      return true;
    }
  }
  
  return false;
}