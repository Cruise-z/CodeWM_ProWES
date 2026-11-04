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

Food::Food() : position_{0, 0}, is_active_(false) {}

std::pair<int, int> Food::Generate() {
  // Simple random generation for demonstration
  // In a real implementation, this might use a more sophisticated algorithm
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis(0, 19);  // Assuming 20x20 map
  
  position_.first = dis(gen);
  position_.second = dis(gen);
  is_active_ = true;
  
  return position_;
}

std::pair<int, int> Food::Consume() {
  if (!is_active_) {
    // Return invalid position if no food is active
    return {-1, -1};
  }
  
  is_active_ = false;
  return position_;
}