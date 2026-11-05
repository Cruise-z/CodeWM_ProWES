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

Food::Food() : is_present_(false) {
  // Initialize food as not present
  position_ = {0, 0};
}

void Food::Generate(const Map& map) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, map.GetWidth() - 1);
  static std::uniform_int_distribution<> dis_y(0, map.GetHeight() - 1);
  
  // Generate random position within map boundaries
  position_ = {dis_x(gen), dis_y(gen)};
  
  // Mark food as present
  is_present_ = true;
}

void Food::Consume() {
  // Mark food as not present when consumed
  is_present_ = false;
}

std::pair<int, int> Food::GetPosition() const {
  // Return current position of the food
  return position_;
}

bool Food::IsPresent() const {
  // Return whether food is currently present in the game
  return is_present_;
}