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

Food::Food(const std::vector<int16_t>& position)
    : position_(position), consumed_(false) {}

void Food::Generate(int16_t map_width, int16_t map_height) {
  // Create a random device and generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  
  // Create uniform distributions for x and y coordinates
  std::uniform_int_distribution<int16_t> x_dist(0, map_width - 1);
  std::uniform_int_distribution<int16_t> y_dist(0, map_height - 1);
  
  // Generate new random position
  position_ = {x_dist(gen), y_dist(gen)};
  
  // Reset consumed flag
  consumed_ = false;
}

void Food::Consume() {
  consumed_ = true;
}

bool Food::IsConsumed() const {
  return consumed_;
}

const std::vector<int16_t>& Food::GetPosition() const {
  return position_;
}