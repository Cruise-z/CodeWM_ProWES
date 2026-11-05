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
#include <random>

Food::Food(const Map& map) {
  // Generate initial food position
  Generate(map, {});
}

void Food::Generate(const Map& map, const std::vector<Position>& snake_positions) {
  std::random_device rd;
  std::mt19937 gen(rd());
  
  // Create a set of occupied positions for quick lookup
  std::set<Position> occupied_positions(snake_positions.begin(), snake_positions.end());
  
  // Keep generating until we find a valid position
  Position new_position;
  bool valid_position_found = false;
  
  while (!valid_position_found) {
    // Generate random position within map boundaries
    std::uniform_int_distribution<> width_dist(0, map.GetWidth() - 1);
    std::uniform_int_distribution<> height_dist(0, map.GetHeight() - 1);
    
    new_position = {width_dist(gen), height_dist(gen)};
    
    // Check if this position is not occupied by the snake
    if (occupied_positions.find(new_position) == occupied_positions.end()) {
      valid_position_found = true;
    }
  }
  
  position_ = new_position;
}

Position Food::Consume() {
  // Return the position where food was consumed
  return position_;
}

Position Food::GetPosition() const {
  return position_;
}