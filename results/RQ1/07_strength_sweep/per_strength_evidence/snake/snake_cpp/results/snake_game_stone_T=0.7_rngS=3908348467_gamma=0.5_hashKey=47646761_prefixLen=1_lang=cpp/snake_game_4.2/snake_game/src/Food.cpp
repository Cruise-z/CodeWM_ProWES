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

Food::Food() : position_(0, 0) {}

std::pair<int, int> Food::Generate(const std::pair<int, int>& bounds) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_width(0, bounds.first - 1);
  std::uniform_int_distribution<> dis_height(0, bounds.second - 1);
  
  // Generate random position within bounds
  position_.first = dis_width(gen);
  position_.second = dis_height(gen);
  
  return position_;
}

std::pair<int, int> Food::Consume() {
  // Return current food position when consumed
  return position_;
}