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

Snake::Snake(std::pair<int, int> initial_position)
    : current_direction_(Direction::RIGHT) {
  body_.push_back(initial_position);
}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on direction
  auto head = body_.front();
  switch (direction) {
    case Direction::UP:
      head.second -= 1;
      break;
    case Direction::DOWN:
      head.second += 1;
      break;
    case Direction::LEFT:
      head.first -= 1;
      break;
    case Direction::RIGHT:
      head.first += 1;
      break;
  }
  
  // Insert new head position at beginning of body
  body_.insert(body_.begin(), head);
}

void Snake::Grow() {
  // Simply add a new segment at the tail (last element)
  // This will be handled automatically by the vector behavior
  // We don't need to explicitly add anything since the tail
  // will naturally extend when we move and don't remove the tail
  // In practice, we'll remove the tail in the game loop when not growing
  // But for now, just mark that we want to grow (this is more of a semantic marker)
  // The actual growth happens in the game loop
}

size_t Snake::GetLength() const {
  return body_.size();
}

std::pair<int, int> Snake::GetHeadPosition() const {
  if (body_.empty()) {
    throw std::runtime_error("Snake has no body segments");
  }
  return body_.front();
}

const std::vector<std::pair<int, int>>& Snake::GetPositions() const {
  return body_;
}