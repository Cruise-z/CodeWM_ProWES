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

Snake::Snake(const Position& head_position) : direction_(Direction::kRight) {
  body_.push_back(head_position);
}

void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  Position old_head = body_.front();
  
  // Calculate new head position based on direction
  Position new_head = old_head;
  switch (direction_) {
    case Direction::kUp:
      new_head.second -= 1;
      break;
    case Direction::kDown:
      new_head.second += 1;
      break;
    case Direction::kLeft:
      new_head.first -= 1;
      break;
    case Direction::kRight:
      new_head.first += 1;
      break;
  }
  
  // Insert new head at the beginning
  body_.insert(body_.begin(), new_head);
  
  // Remove tail (last element)
  body_.pop_back();
}

void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the position of the tail
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

size_t Snake::GetLength() const {
  return body_.size();
}

Snake::Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

std::vector<Snake::Position> Snake::GetBodyPositions() const {
  return body_;
}