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

Food::Food() : position_{0, 0}, is_active_{false} {}

void Food::Generate(const Map& map) {
  // If food is already active, don't generate a new one
  if (is_active_) {
    return;
  }

  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> y_dist(0, map.GetHeight() - 1);

  // Generate a random position until we find one that's not occupied by the snake
  Point new_position;
  do {
    new_position = {x_dist(gen), y_dist(gen)};
  } while (new_position.x < 0 || new_position.x >= map.GetWidth() ||
           new_position.y < 0 || new_position.y >= map.GetHeight());

  position_ = new_position;
  is_active_ = true;
}

void Food::Consume() {
  is_active_ = false;
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsActive() const {
  return is_active_;
}