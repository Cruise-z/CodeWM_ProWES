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

Food::Food() : position_({0, 0}), consumed_(true) {}

std::pair<int, int> Food::Generate(const Map& map) {
  // If food is already consumed, generate a new position
  if (consumed_) {
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> width_dist(0, map.GetWidth() - 1);
    std::uniform_int_distribution<> height_dist(0, map.GetHeight() - 1);
    
    position_ = {width_dist(gen), height_dist(gen)};
    consumed_ = false;
  }
  
  return position_;
}

std::pair<int, int> Food::Consume() {
  // Mark food as consumed
  consumed_ = true;
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}