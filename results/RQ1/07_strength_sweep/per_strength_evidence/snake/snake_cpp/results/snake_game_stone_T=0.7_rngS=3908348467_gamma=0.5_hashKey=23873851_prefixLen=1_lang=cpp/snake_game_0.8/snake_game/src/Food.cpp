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
    : map_width_(map_width),
      map_height_(map_height),
      rng_(std::random_device{}()) {
  if (map_width <= 0 || map_height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
  
  // Generate initial food position
  Generate(Snake(Point(0, 0))); // Dummy snake for initial generation
}

void Food::Generate(const Snake& snake) {
  // Create a set of all possible positions
  std::vector<Point> possible_positions;
  for (int32_t x = 0; x < map_width_; ++x) {
    for (int32_t y = 0; y < map_height_; ++y) {
      possible_positions.emplace_back(x, y);
    }
  }
  
  // Remove positions occupied by the snake
  const auto snake_body = snake.GetBody();
  possible_positions.erase(
      std::remove_if(possible_positions.begin(), possible_positions.end(),
                     [&snake_body](const Point& pos) {
                       return std::find(snake_body.begin(), snake_body.end(), pos) !=
                              snake_body.end();
                     }),
      possible_positions.end());
  
  // If no valid positions remain, throw an exception
  if (possible_positions.empty()) {
    throw std::runtime_error("No valid positions available for food generation");
  }
  
  // Select a random position from the remaining valid positions
  std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
  position_ = possible_positions[dist(rng_)];
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed(const Point& snake_head) const {
  return position_.x == snake_head.x && position_.y == snake_head.y;
}