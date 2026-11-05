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

Food::Food(std::pair<int, int> position)
    : position_(position), active_(true) {}

void Food::generate(int max_x, int max_y) {
  // Create a random device and generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  
  // Create uniform distributions for x and y coordinates
  std::uniform_int_distribution<> dis_x(0, max_x);
  std::uniform_int_distribution<> dis_y(0, max_y);
  
  // Generate new random position
  position_ = std::make_pair(dis_x(gen), dis_y(gen));
  
  // Activate the food
  active_ = true;
}

void Food::consume() {
  // Deactivate the food when consumed
  active_ = false;
}

std::pair<int, int> Food::get_position() const {
  return position_;
}

bool Food::is_active() const {
  return active_;
}