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

std::pair<int, int> Food::Generate(const Map& map) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_width(0, map.GetWidth() - 1);
  static std::uniform_int_distribution<> dis_height(0, map.GetHeight() - 1);
  
  // Generate a random position within the map bounds
  position_ = {dis_width(gen), dis_height(gen)};
  
  return position_;
}

void Food::Consume(std::pair<int, int> position) {
  // Simply mark the food as consumed by setting its position to an invalid value
  // In a more complex implementation, this might trigger regeneration
  position_ = position;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}