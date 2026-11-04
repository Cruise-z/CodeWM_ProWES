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

Food::Food() : available_(false) {
  // Food is initially not available
}

void Food::generate(const Map& map) {
  // Generate a random position for the food
  std::random_device rd;
  std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map.getWidth() - 1);
  std::uniform_int_distribution<> dis_y(0, map.getHeight() - 1);
  
  // Create a new position
  position_ = {dis_x(gen), dis_y(gen)};
  
  // Mark food as available
  available_ = true;
}

void Food::consume() {
  // Mark food as not available when consumed
  available_ = false;
}

std::vector<int> Food::getPosition() const {
  // Return the current position of the food
  return position_;
}

bool Food::isAvailable() const {
  // Return whether food is currently available
  return available_;
}