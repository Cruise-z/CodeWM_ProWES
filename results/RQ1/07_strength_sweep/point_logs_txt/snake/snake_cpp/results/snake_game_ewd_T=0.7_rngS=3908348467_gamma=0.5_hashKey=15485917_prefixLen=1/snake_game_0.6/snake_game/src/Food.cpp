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
    : position_({0, 0}),
      rng_(std::random_device{}()) {
}

void Food::Generate(int map_width, int map_height, 
                    const std::vector<Point>& occupied_positions) {
  if (map_width <= 0 || map_height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
  
  // Generate a random position until we find one that's not occupied
  std::uniform_int_distribution<int> x_dist(0, map_width - 1);
  std::uniform_int_distribution<int> y_dist(0, map_height - 1);
  
  Point new_position;
  bool is_valid = false;
  
  do {
    new_position = {x_dist(rng_), y_dist(rng_)};
    // Check if this position is already occupied by the snake
    is_valid = std::find_if(occupied_positions.begin(), occupied_positions.end(),
                           [&new_position](const Point& pos) {
                             return pos.first == new_position.first && 
                                    pos.second == new_position.second;
                           }) == occupied_positions.end();
  } while (!is_valid);
  
  position_ = new_position;
}

bool Food::Consume() {
  // For now, just return true to indicate consumption
  // In a more complex implementation, this might involve state tracking
  return true;
}

Point Food::GetPosition() const {
  return position_;
}