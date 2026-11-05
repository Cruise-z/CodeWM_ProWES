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

Food::Food(const Point& map_size)
    : position_(0, 0),
      consumed_(true),  // Start as consumed so Generate will place it
      rng_(std::random_device{}()) {
  // Initialize with a random position
  Generate(Snake(Point(0, 0)), map_size);
}

void Food::Generate(const Snake& snake, const Point& map_size) {
  if (map_size.x <= 0 || map_size.y <= 0) {
    throw std::invalid_argument("Map size must be positive");
  }
  
  // Create a set of all possible positions
  std::vector<Point> possible_positions;
  for (int32_t x = 0; x < map_size.x; ++x) {
    for (int32_t y = 0; y < map_size.y; ++y) {
      possible_positions.emplace_back(x, y);
    }
  }
  
  // Remove positions occupied by the snake
  possible_positions.erase(
      std::remove_if(possible_positions.begin(), possible_positions.end(),
                     [&snake](const Point& p) {
                       // Check if any snake segment occupies this position
                       for (const auto& segment : snake.segments_) {
                         if (segment.x == p.x && segment.y == p.y) {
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
  
  // Select a random position from the remaining valid positions
  std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
  position_ = possible_positions[dist(rng_)];
  consumed_ = false;
}

Point Food::Consume() {
  if (consumed_) {
    throw std::logic_error("Cannot consume already consumed food");
  }
  
  Point pos = position_;
  consumed_ = true;
  return pos;
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}