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

Food::Food() : position_{0, 0}, available_(false) {}

void Food::generate(int map_width, int map_height) {
  if (map_width <= 0 || map_height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
  
  // Initialize random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map_width - 1);
  std::uniform_int_distribution<> dis_y(0, map_height - 1);
  
  // Generate random position within map boundaries
  position_ = {dis_x(gen), dis_y(gen)};
  available_ = true;
}

void Food::consume() {
  available_ = false;
}

bool Food::is_available() const {
  return available_;
}

Food::Position Food::get_position() const {
  return position_;
}

void Food::set_position(const Position& pos) {
  position_ = pos;
  available_ = true;
}

}  // namespace snake_game