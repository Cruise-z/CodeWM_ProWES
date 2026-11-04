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
#include <algorithm>
#include <random>

Food::Food() : position_{0, 0}, rng_(std::random_device{}()), is_available_(false) {
  // Initially food is not available
  is_available_ = false;
}

void Food::Generate() {
  // Generate a random position within map bounds
  // For simplicity, we'll assume a fixed map size here
  // In a real implementation, this would depend on the map dimensions
  std::uniform_int_distribution<int16_t> x_dist(-10, 10);
  std::uniform_int_distribution<int16_t> y_dist(-10, 10);
  
  position_.x = x_dist(rng_);
  position_.y = y_dist(rng_);
  
  // Mark food as available
  is_available_ = true;
}

void Food::Consume() {
  // When food is consumed, mark it as unavailable
  is_available_ = false;
}

Position Food::GetPosition() const {
  return position_;
}

bool Food::IsAvailable() const {
  return is_available_;
}