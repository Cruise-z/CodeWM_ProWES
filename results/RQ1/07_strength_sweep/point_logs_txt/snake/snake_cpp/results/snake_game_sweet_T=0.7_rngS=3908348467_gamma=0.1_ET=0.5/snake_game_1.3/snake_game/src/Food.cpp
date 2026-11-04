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

Food::Food(int32_t map_width, int32_t map_height)
    : position_(0, 0),
      rng_(std::random_device{}()),
      is_active_(false) {
  // Initialize with a random position within bounds
  Generate(*static_cast<const Snake*>(nullptr), map_width, map_height);
}

Food::Food(const Point& position)
    : position_(position),
      rng_(std::random_device{}()),
      is_active_(true) {}

void Food::Generate(const Snake& snake, int32_t map_width, int32_t map_height) {
  if (map_width <= 0 || map_height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }

  // Create a set of all possible positions
  std::vector<Point> possible_positions;
  for (int32_t x = 0; x < map_width; ++x) {
    for (int32_t y = 0; y < map_height; ++y) {
      possible_positions.emplace_back(x, y);
    }
  }

  // Remove snake positions from possible positions
  possible_positions.erase(
      std::remove_if(possible_positions.begin(), possible_positions.end(),
                     [&snake](const Point& p) {
                       // Check if point is part of snake body
                       for (const auto& segment : snake.body_) {
                         if (segment.x == p.x && segment.y == p.y) {
                           return true;
                         }
                       }
                       return false;
                     }),
      possible_positions.end());

  // If no valid positions left, throw an exception
  if (possible_positions.empty()) {
    throw std::runtime_error("No valid positions available for food generation");
  }

  // Choose a random position from remaining valid positions
  std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
  position_ = possible_positions[dist(rng_)];
  is_active_ = true;
}

Point Food::GetPosition() const {
  return position_;
}

void Food::Consume() {
  is_active_ = false;
}