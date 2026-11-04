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

Food::Food(int map_width, int map_height)
    : position_{0, 0},
      consumed_(true),
      rng_(std::random_device{}()) {
  // Initialize with invalid position and mark as consumed
  // This will force generation on first call to Generate
  position_ = Point{-1, -1};
  consumed_ = true;
}

void Food::Generate(const class Snake& snake, int map_width, int map_height) {
  if (map_width <= 0 || map_height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
  
  // Create a set of all possible positions
  std::vector<Point> possible_positions;
  for (int x = 0; x < map_width; ++x) {
    for (int y = 0; y < map_height; ++y) {
      possible_positions.push_back(Point{x, y});
    }
  }
  
  // Remove positions occupied by the snake
  auto snake_segments = snake.GetSegments();
  possible_positions.erase(
    std::remove_if(possible_positions.begin(), possible_positions.end(),
      [&snake_segments](const Point& p) {
        return std::find(snake_segments.begin(), snake_segments.end(), p) 
               != snake_segments.end();
      }),
    possible_positions.end()
  );
  
  // If no positions left, we have a problem
  if (possible_positions.empty()) {
    throw std::runtime_error("No valid positions available for food generation");
  }
  
  // Choose a random position from remaining possibilities
  std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
  size_t random_index = dist(rng_);
  position_ = possible_positions[random_index];
  consumed_ = false;
}

Point Food::Consume() {
  if (consumed_) {
    throw std::runtime_error("Cannot consume already consumed food");
  }
  
  Point consumed_pos = position_;
  consumed_ = true;
  return consumed_pos;
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}