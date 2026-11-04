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

Food::Food()
    : position_({0, 0}) {}

void Food::generate(int map_width, int map_height) {
  // Generate food at a random position within the map boundaries
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map_width - 1);
  std::uniform_int_distribution<> dis_y(0, map_height - 1);
  
  position_[0] = dis_x(gen);
  position_[1] = dis_y(gen);
}

std::vector<int> Food::consume() {
  // Consume the food and return its position
  return position_;
}

std::vector<int> Food::getPosition() const {
  // Get the food's position
  return position_;
}

void Food::setPosition(const std::vector<int>& position) {
  // Set the food's position
  position_ = position;
}