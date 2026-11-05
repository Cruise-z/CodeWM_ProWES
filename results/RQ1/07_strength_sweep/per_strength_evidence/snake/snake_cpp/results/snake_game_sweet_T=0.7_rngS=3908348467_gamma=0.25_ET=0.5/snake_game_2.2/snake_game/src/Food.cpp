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

Food::Food() : position_(0, 0), rng_(std::chrono::duration_cast<std::chrono::milliseconds>(
                                    std::chrono::system_clock::now().time_since_epoch())
                                    .count()) {}

Position Food::Generate(const Map& map, const Snake& snake) {
  // Create a list of all possible positions on the map
  std::vector<Position> possible_positions;
  for (int x = 0; x < map.GetWidth(); ++x) {
    for (int y = 0; y < map.GetHeight(); ++y) {
      Position pos(x, y);
      // Skip positions occupied by the snake
      if (std::find_if(snake.GetBodyPositions().begin(), snake.GetBodyPositions().end(),
                       [&pos](const Position& p) { return p.x == pos.x && p.y == pos.y; }) 
          == snake.GetBodyPositions().end()) {
        possible_positions.push_back(pos);
      }
    }
  }

  // If there are no possible positions, throw an exception
  if (possible_positions.empty()) {
    throw std::runtime_error("No valid positions available for food generation");
  }

  // Choose a random position from the possible positions
  std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
  size_t index = dist(rng_);
  position_ = possible_positions[index];
  
  return position_;
}

Position Food::Consume() {
  // For simplicity, we'll just return the current position
  // In a more complex implementation, this might reset the position
  Position consumed_position = position_;
  // Mark food as consumed by setting position to invalid or resetting it
  position_ = Position(-1, -1);  // Invalid position marker
  return consumed_position;
}

Position Food::GetPosition() const {
  return position_;
}