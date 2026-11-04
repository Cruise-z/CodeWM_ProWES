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
#include <cassert>

Food::Food(uint16_t map_width, uint16_t map_height)
    : position_(0, 0),
      consumed_(false),
      map_width_(map_width),
      map_height_(map_height),
      rng_(std::random_device{}()) {
  // Initialize with a random position
  Generate(Snake(Position(0, 0))); // Placeholder snake for initial generation
}

void Food::Generate(const Snake& snake) {
  // Reset consumed flag
  consumed_ = false;
  
  // Create a set of all possible positions
  std::vector<Position> possible_positions;
  for (uint16_t x = 0; x < map_width_; ++x) {
    for (uint16_t y = 0; y < map_height_; ++y) {
      possible_positions.emplace_back(x, y);
    }
  }
  
  // Remove positions occupied by the snake
  const auto snake_positions = snake.GetBodyPositions();
  possible_positions.erase(
      std::remove_if(possible_positions.begin(), possible_positions.end(),
                     [&snake_positions](const Position& pos) {
                       return std::find(snake_positions.begin(),
                                        snake_positions.end(),
                                        pos) != snake_positions.end();
                     }),
      possible_positions.end());
  
  // If no valid positions remain, we're in a corner case
  // For simplicity, we'll just pick the first available position
  // In a real game, this would be handled more gracefully
  if (possible_positions.empty()) {
    position_ = Position(0, 0);
  } else {
    // Pick a random valid position
    std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
    position_ = possible_positions[dist(rng_)];
  }
}

Position Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}

void Food::Consume() {
  consumed_ = true;
}