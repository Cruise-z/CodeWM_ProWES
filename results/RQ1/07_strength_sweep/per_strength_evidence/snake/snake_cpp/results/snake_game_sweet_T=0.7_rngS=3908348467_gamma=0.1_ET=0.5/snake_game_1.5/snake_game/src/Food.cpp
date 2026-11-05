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

Food::Food(uint32_t map_width, uint32_t map_height)
    : map_width_(map_width),
      map_height_(map_height),
      rng_(std::random_device{}()) {
  // Initialize with a random position
  Generate(Snake(Point(0, 0))); // Pass a dummy snake for initialization
}

void Food::Generate(const Snake& snake) {
  // Create a set of all possible positions
  std::vector<Point> possible_positions;
  for (uint32_t x = 0; x < map_width_; ++x) {
    for (uint32_t y = 0; y < map_height_; ++y) {
      possible_positions.emplace_back(x, y);
    }
  }

  // Remove positions occupied by the snake
  possible_positions.erase(
      std::remove_if(possible_positions.begin(), possible_positions.end(),
                     [&snake](const Point& pos) {
                       // Check if any snake segment occupies this position
                       for (const auto& segment : snake.GetBody()) {
                         if (segment.x == pos.x && segment.y == pos.y) {
                           return true;
                         }
                       }
                       return false;
                     }),
      possible_positions.end());

  // If no valid positions remain, throw an exception
  if (possible_positions.empty()) {
    throw std::runtime_error("No valid positions available for food generation");
  }

  // Choose a random position from the remaining valid positions
  std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
  position_ = possible_positions[dist(rng_)];
}

Point Food::GetPosition() const {
  return position_;
}

void Food::Consume(const Snake& snake) {
  // When food is consumed, generate new food at a different location
  Generate(snake);
}