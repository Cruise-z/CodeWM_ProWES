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

Food::Food() : Food({0, 0}) {
  // Default constructor will be overridden by generate method
}

Food::Food(std::pair<int, int> position)
    : position_(position), consumed_(false) {
  // Initialize food at specified position
}

void Food::generate(int map_width, int map_height) {
  // Create random device and generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  
  // Create uniform distributions for x and y coordinates
  std::uniform_int_distribution<> dis_x(0, map_width - 1);
  std::uniform_int_distribution<> dis_y(0, map_height - 1);
  
  // Generate random position within map boundaries
  position_ = {dis_x(gen), dis_y(gen)};
  
  // Mark food as not consumed
  consumed_ = false;
}

std::pair<int, int> Food::get_position() const {
  return position_;
}

bool Food::is_consumed() const {
  return consumed_;
}

void Food::consume() {
  consumed_ = true;
}

}  // namespace snake_game