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

Food::Food()
    : position_(0, 0),
      rng_(std::random_device{}()),
      dist_x_(0, 19),   // Default range for 20x20 map
      dist_y_(0, 19) {
  // Initialize with a default position
  position_ = Position(dist_x_(rng_), dist_y_(rng_));
}

void Food::Generate(const Snake& snake, int map_width, int map_height) {
  // Create a vector of all possible positions
  std::vector<Position> available_positions;
  
  // Fill with all positions in the map
  for (int x = 0; x < map_width; ++x) {
    for (int y = 0; y < map_height; ++y) {
      available_positions.emplace_back(x, y);
    }
  }
  
  // Remove positions occupied by the snake
  const auto snake_body = snake.GetBody();
  available_positions.erase(
      std::remove_if(available_positions.begin(), available_positions.end(),
                     [&snake_body](const Position& pos) {
                       return std::find(snake_body.begin(), snake_body.end(), pos) != 
                              snake_body.end();
                     }),
      available_positions.end());
  
  // If there are no available positions, throw an exception
  if (available_positions.empty()) {
    throw std::runtime_error("No available positions for food generation");
  }
  
  // Select a random position from the available ones
  std::uniform_int_distribution<size_t> dist_idx(0, available_positions.size() - 1);
  position_ = available_positions[dist_idx(rng_)];
}

bool Food::Consume(const Position& snake_head_position) {
  if (position_.x == snake_head_position.x && position_.y == snake_head_position.y) {
    return true;
  }
  return false;
}

Position Food::GetPosition() const {
  return position_;
}