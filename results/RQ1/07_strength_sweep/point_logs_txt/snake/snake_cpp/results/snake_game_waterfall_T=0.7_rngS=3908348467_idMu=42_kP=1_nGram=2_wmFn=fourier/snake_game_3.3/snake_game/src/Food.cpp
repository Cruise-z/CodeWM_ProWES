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

Food::Food() : is_available_(false), rng_(std::random_device{}()) {}

void Food::Generate(const Map& map) {
  if (is_available_) {
    return; // Food already exists
  }

  // Create a predicate to check if a position is valid (not occupied by snake)
  auto is_valid_position = [&map, this](const Point& pos) -> bool {
    return map.IsWithinBounds(pos) && !map.IsCollisionWithSnake(pos, snake_);
  };

  // Generate random positions until we find a valid one
  std::uniform_int_distribution<int> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<int> y_dist(0, map.GetHeight() - 1);

  Point candidate_pos;
  do {
    candidate_pos = Point(x_dist(rng_), y_dist(rng_));
  } while (!is_valid_position(candidate_pos));

  position_ = candidate_pos;
  is_available_ = true;
}

void Food::Consume() {
  is_available_ = false;
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsAvailable() const {
  return is_available_;
}