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
#include <functional>

Food::Food() : position_(), consumed_(true), rng_(std::random_device{}()) {
  // Food starts as consumed and needs to be generated before use
}

void Food::Generate() {
  // Generate a random position within valid map bounds
  // For simplicity, assume map is at least 1x1
  std::uniform_int_distribution<int16_t> x_dist(0, 19);  // Assuming map size 20x20
  std::uniform_int_distribution<int16_t> y_dist(0, 19);
  
  position_.x = x_dist(rng_);
  position_.y = y_dist(rng_);
  
  // Mark as not consumed
  consumed_ = false;
}

void Food::Consume() {
  // Mark food as consumed
  consumed_ = true;
}

Position Food::GetPosition() const {
  return position_;
}

void Food::SetPosition(const Position& position) {
  position_ = position;
}

bool Food::IsConsumed() const {
  return consumed_;
}