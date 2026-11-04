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
#include <iterator>

Food::Food(int32_t map_width, int32_t map_height)
    : map_width_(map_width),
      map_height_(map_height),
      rng_(std::random_device{}()),
      x_dist_(0, map_width - 1),
      y_dist_(0, map_height - 1) {
  // Initialize with a random position
  Generate(Snake(Point(0, 0)));  // Placeholder snake for initial generation
}

void Food::Generate(const Snake& snake) {
  // Create a vector of all possible positions
  std::vector<Point> possible_positions;
  for (int32_t x = 0; x < map_width_; ++x) {
    for (int32_t y = 0; y < map_height_; ++y) {
      possible_positions.emplace_back(x, y);
    }
  }

  // Remove positions occupied by the snake
  auto snake_segments = snake.GetSegments();
  possible_positions.erase(
      std::remove_if(possible_positions.begin(), possible_positions.end(),
                     [&snake_segments](const Point& p) {
                       return std::find(snake_segments.begin(), snake_segments.end(),
                                        p) != snake_segments.end();
                     }),
      possible_positions.end());

  // If there are no valid positions, we might want to handle this case
  // For now, we'll just pick the first available position or a fallback
  if (possible_positions.empty()) {
    position_ = Point(0, 0);
  } else {
    // Pick a random position from the remaining valid ones
    std::uniform_int_distribution<size_t> pos_dist(0, possible_positions.size() - 1);
    position_ = possible_positions[pos_dist(rng_)];
  }
}

Point Food::Consume() {
  // Return the position where food was consumed
  Point consumed_position = position_;
  
  // In a real implementation, we might want to mark food as "eaten"
  // and generate new food, but for now we just return the position
  
  return consumed_position;
}

Point Food::GetPosition() const {
  return position_;
}