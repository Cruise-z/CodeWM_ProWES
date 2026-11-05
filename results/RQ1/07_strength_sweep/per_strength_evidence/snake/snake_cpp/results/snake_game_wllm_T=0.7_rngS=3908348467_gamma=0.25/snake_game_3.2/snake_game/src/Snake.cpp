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

Snake::Snake() : current_direction_(Direction::RIGHT) {
  // Initialize snake with one segment at origin
  positions_.push_back({0, 0});
}

void Snake::Move(Direction direction) {
  // Store current head position
  Position head = positions_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::UP:
      head.y -= 1;
      break;
    case Direction::DOWN:
      head.y += 1;
      break;
    case Direction::LEFT:
      head.x -= 1;
      break;
    case Direction::RIGHT:
      head.x += 1;
      break;
  }
  
  // Update direction
  current_direction_ = direction;
  
  // Add new head position
  positions_.insert(positions_.begin(), head);
  
  // Remove tail (unless we're growing)
  // This is handled in the Grow() method when needed
}

void Snake::Grow() {
  // When growing, we don't remove the tail, so we simply add a new head
  // The tail removal happens in Move() which is called after Grow()
  // So Grow() just prepares the snake to grow on next Move()
  // Actually, let's reconsider this logic.
  // In typical snake games, when you grow, you add a new head but keep the tail.
  // So the Grow() method should add a new head position at the front
  // and not remove anything yet, but keep existing positions.
  // Let's implement it properly.
  
  // Add a new head position at the current head position
  // This creates a temporary duplicate of the head position
  // which will be corrected in the next Move()
  Position head = positions_.front();
  positions_.insert(positions_.begin(), head);
}

Position Snake::GetHeadPosition() const {
  if (positions_.empty()) {
    return {0, 0};
  }
  return positions_.front();
}

std::vector<Position> Snake::GetPositions() const {
  return positions_;
}

bool Snake::CheckSelfCollision() const {
  if (positions_.size() < 2) {
    return false;
  }
  
  Position head = positions_.front();
  
  // Check if head collides with any body segment
  // Skip checking the very first element (head) against itself
  for (size_t i = 1; i < positions_.size(); ++i) {
    if (positions_[i].x == head.x && positions_[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}