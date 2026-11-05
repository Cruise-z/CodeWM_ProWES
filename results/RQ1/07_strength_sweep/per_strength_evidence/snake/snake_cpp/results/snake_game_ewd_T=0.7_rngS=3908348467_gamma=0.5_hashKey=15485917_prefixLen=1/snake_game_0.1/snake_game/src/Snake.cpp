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

Snake::Snake() : direction_(Direction::RIGHT) {
  // Initialize snake with a single segment at position (0, 0)
  body_.push_back({0, 0});
}

void Snake::move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  std::vector<int> new_head = body_.front();
  switch (direction) {
    case Direction::UP:
      new_head[1] -= 1;
      break;
    case Direction::DOWN:
      new_head[1] += 1;
      break;
    case Direction::LEFT:
      new_head[0] -= 1;
      break;
    case Direction::RIGHT:
      new_head[0] += 1;
      break;
  }
  
  // Insert new head position at beginning of body
  body_.insert(body_.begin(), new_head);
  
  // Remove tail segment (last element) to simulate movement
  body_.pop_back();
}

void Snake::grow() {
  // Get the position of the tail
  std::vector<int> tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

std::vector<int> Snake::getPosition() const {
  // Return the position of the snake's head
  return body_.front();
}

void Snake::setPosition(const std::vector<int>& position) {
  // Set the position of the snake's head
  body_.front() = position;
}

int Snake::getLength() const {
  // Return the total number of segments in the snake
  return static_cast<int>(body_.size());
}