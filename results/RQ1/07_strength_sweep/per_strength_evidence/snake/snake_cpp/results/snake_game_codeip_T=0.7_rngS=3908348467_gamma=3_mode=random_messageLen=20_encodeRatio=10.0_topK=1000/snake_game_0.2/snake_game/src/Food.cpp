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

Food::Food() : consumed_(true) {
  // Food starts as consumed until generated
}

void Food::generate(const Map& map) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> width_dist(0, map.getWidth() - 1);
  static std::uniform_int_distribution<> height_dist(0, map.getHeight() - 1);
  
  // Generate a random position
  Position random_pos = {width_dist(gen), height_dist(gen)};
  
  // Set the food position
  position_ = random_pos;
  consumed_ = false;
}

Position Food::consume() {
  // Mark food as consumed and return its position
  consumed_ = true;
  return position_;
}

Position Food::getPosition() const {
  return position_;
}

bool Food::isConsumed() const {
  return consumed_;
}