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

namespace snake_game {

Food::Food()
    : position_({0, 0}),
      active_(false) {
}

void Food::generate(const Position& boundaries_min, const Position& boundaries_max) {
  // Initialize random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  
  // Create distributions for x and y coordinates
  std::uniform_int_distribution<> x_dist(boundaries_min.first, boundaries_max.first);
  std::uniform_int_distribution<> y_dist(boundaries_min.second, boundaries_max.second);
  
  // Generate random position within boundaries
  position_ = {x_dist(gen), y_dist(gen)};
  
  // Mark food as active
  active_ = true;
}

void Food::consume() {
  // Mark food as inactive when consumed
  active_ = false;
}

void Food::set_position(const Position& position) {
  position_ = position;
}

Food::Position Food::get_position() const {
  return position_;
}

bool Food::is_active() const {
  return active_;
}

}  // namespace snake_game