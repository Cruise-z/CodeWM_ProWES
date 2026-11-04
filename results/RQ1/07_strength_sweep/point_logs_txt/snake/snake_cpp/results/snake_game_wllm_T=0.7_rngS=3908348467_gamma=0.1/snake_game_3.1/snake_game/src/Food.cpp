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

#include "Food.h"
#include <algorithm>
#include <stdexcept>

Food::Food() : position_{0, 0}, is_active_(false), rng_(std::random_device{}()) {
}

void Food::Generate(const Map& map, const Snake& snake) {
  if (is_active_) {
    // Food already exists, don't overwrite it
    return;
  }

  // Create a list of all possible positions
  std::vector<Position> possible_positions;
  for (uint32_t x = 0; x < map.GetWidth(); ++x) {
    for (uint32_t y = 0; y < map.GetHeight(); ++y) {
      Position pos{x, y};
      // Skip positions occupied by the snake
      bool occupied_by_snake = std::any_of(snake.GetBody().begin(), snake.GetBody().end(),
                                           [&pos](const Position& segment) {
        return segment.x == pos.x && segment.y == pos.y;
      });
      
      if (!occupied_by_snake && map.IsValidPosition(pos)) {
        possible_positions.push_back(pos);
      }
    }
  }
  
  if (possible_positions.empty()) {
    // No valid positions available, this shouldn't happen in normal gameplay
    throw std::runtime_error("No valid position found for food generation");
  }
  
  // Select a random position from the valid ones
  std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
  position_ = possible_positions[dist(rng_)];
  is_active_ = true;
}

void Food::Consume() {
  is_active_ = false;
}

bool Food::IsAtPosition(const Position& position) const {
  return is_active_ && position_.x == position.x && position_.y == position.y;
}

Position Food::GetPosition() const {
  return position_;
}