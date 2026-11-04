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
    : position_{0, 0},
      consumed_(true),  // Initially marked as consumed
      rng_(std::random_device{}()) {
}

Point Food::Generate(const Point& map_min, const Point& map_max, const Snake& snake) {
  // Validate input bounds
  if (map_min.x > map_max.x || map_min.y > map_max.y) {
    throw std::invalid_argument("Invalid map bounds provided to Generate");
  }

  // Create a list of all possible positions
  std::vector<Point> possible_positions;
  for (int32_t x = map_min.x; x <= map_max.x; ++x) {
    for (int32_t y = map_min.y; y <= map_max.y; ++y) {
      Point candidate{x, y};
      // Check if this position is occupied by the snake
      bool is_occupied = false;
      for (const auto& segment : snake.GetBody()) {
        if (segment == candidate) {
          is_occupied = true;
          break;
        }
      }
      
      if (!is_occupied) {
        possible_positions.push_back(candidate);
      }
    }
  }

  // If no valid positions found, throw an exception
  if (possible_positions.empty()) {
    throw std::runtime_error("No valid position available for food generation");
  }

  // Pick a random valid position
  std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
  size_t random_index = dist(rng_);
  position_ = possible_positions[random_index];
  consumed_ = false;

  return position_;
}

void Food::Consume() {
  consumed_ = true;
}

bool Food::IsConsumed() const {
  return consumed_;
}

Point Food::GetPosition() const {
  return position_;
}