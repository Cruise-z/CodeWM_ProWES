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

Food::Food(const Point& map_size)
    : position_(map_size.x / 2, map_size.y / 2),
      consumed_(false),
      rng_(std::random_device{}()) {}

void Food::Generate(const Snake& snake, const Point& map_size) {
  if (!consumed_) {
    return;
  }

  // Create a vector of all possible positions
  std::vector<Point> possible_positions;
  for (int x = 0; x < map_size.x; ++x) {
    for (int y = 0; y < map_size.y; ++y) {
      possible_positions.emplace_back(x, y);
    }
  }

  // Remove positions occupied by the snake
  possible_positions.erase(
      std::remove_if(possible_positions.begin(), possible_positions.end(),
                     [&snake](const Point& pos) {
                       return std::find(snake.body_.begin(), snake.body_.end(), pos) !=
                              snake.body_.end();
                     }),
      possible_positions.end());

  // If no positions left, we have a problem (snake occupies entire map)
  // But for simplicity, we'll just pick the first position
  if (possible_positions.empty()) {
    position_ = Point(0, 0);
  } else {
    // Pick a random position from remaining possibilities
    std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
    position_ = possible_positions[dist(rng_)];
  }

  consumed_ = false;
}

Point Food::GetPosition() const {
  return position_;
}

void Food::Consume() {
  consumed_ = true;
}

bool Food::IsConsumed() const {
  return consumed_;
}