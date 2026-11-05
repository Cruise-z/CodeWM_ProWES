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

Food::Food() : present_(false) {
  // Initialize with default values
  position_ = {0, 0};
}

void Food::generate(const Map& map) {
  // Generate a random position for food
  std::random_device rd;
  std::mt19937 gen(rd());
  std::uniform_int_distribution<> x_dist(0, map.getWidth() - 1);
  std::uniform_int_distribution<> y_dist(0, map.getHeight() - 1);
  
  // Generate a random position
  position_ = {x_dist(gen), y_dist(gen)};
  
  // Mark food as present
  present_ = true;
}

Position Food::consume() {
  // Return the position where food was consumed
  present_ = false;  // Mark food as no longer present
  return position_;
}

Position Food::getPosition() const {
  return position_;
}

bool Food::isPresent() const {
  return present_;
}