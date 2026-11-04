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
  // Initialize position to invalid coordinates
  position_ = {-1, -1};
}

std::pair<int, int> Food::Generate() {
  // Simple random generation for demonstration
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis(0, 19); // Assuming 20x20 map
  
  position_ = {dis(gen), dis(gen)};
  is_present_ = true;
  return position_;
}

void Food::Consume() {
  is_present_ = false;
  position_ = {-1, -1}; // Mark as invalid position
}

bool Food::IsPresent() const {
  return is_present_;
}