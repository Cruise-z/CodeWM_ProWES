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

Food::Food() : active_(true) {
  // Initialize with a default position
  position_ = {10, 10};
}

void Food::Generate() {
  // In a real implementation, this might use a random number generator
  // For simplicity, we'll just set a fixed position here
  // In a more complex implementation, you might use:
  // std::random_device rd;
  // std::mt19937 gen(rd());
  // std::uniform_int_distribution<> dis_x(0, 19);
  // std::uniform_int_distribution<> dis_y(0, 19);
  // position_ = {dis_x(gen), dis_y(gen)};
  
  // For now, use a simple deterministic approach for testing consistency
  static int counter = 0;
  position_ = {counter % 20, (counter / 20) % 20};
  counter++;
  active_ = true;
}

void Food::Consume() {
  // Mark food as inactive when consumed
  active_ = false;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}