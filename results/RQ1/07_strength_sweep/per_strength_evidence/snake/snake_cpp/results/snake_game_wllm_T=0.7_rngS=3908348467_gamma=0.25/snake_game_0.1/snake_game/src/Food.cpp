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

Food::Food() : position_({0, 0}) {}

void Food::Generate(const Map& map) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> y_dist(0, map.GetHeight() - 1);
  
  // Generate random position until we find a valid one
  // (In a real implementation, we might want to avoid placing food on snake)
  do {
    position_ = {x_dist(gen), y_dist(gen)};
  } while (!map.IsValidPosition(position_));
}

bool Food::IsConsumed(const Snake& snake) const {
  return snake.GetHeadPosition() == Position{position_.first, position_.second};
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}