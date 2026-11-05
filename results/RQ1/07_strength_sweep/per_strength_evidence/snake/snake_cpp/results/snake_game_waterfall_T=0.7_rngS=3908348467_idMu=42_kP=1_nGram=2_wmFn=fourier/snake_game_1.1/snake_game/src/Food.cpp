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
#include <functional>

Food::Food(const Map& map) : consumed_(false), rng_(std::random_device{}()) {
  Generate(map);
}

void Food::Generate(const Map& map) {
  // Create a function to check if a position is occupied by the snake
  auto is_position_occupied = [&map](const Position& pos) -> bool {
    // In a real implementation, we would check against snake body positions
    // For now, we'll just generate a random position
    return false;  // Placeholder - in full implementation would check snake
  };

  // Generate a random position until we find an unoccupied one
  std::uniform_int_distribution<int> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<int> y_dist(0, map.GetHeight() - 1);
  
  Position new_position;
  do {
    new_position = {x_dist(rng_), y_dist(rng_)};
  } while (is_position_occupied(new_position));

  position_ = new_position;
  consumed_ = false;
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