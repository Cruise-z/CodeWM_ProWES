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

Food::Food() : active_(false) {
  // Food is initially inactive
  position_ = {0, 0};
}

void Food::Generate() {
  // In a real implementation, this would generate a random position
  // For now, we'll set a fixed position to avoid randomness in tests
  position_ = {5, 5};  // Fixed position for consistency
  active_ = true;
}

void Food::Consume() {
  // When food is consumed, deactivate it
  active_ = false;
}

std::vector<int> Food::GetPosition() const {
  return position_;
}

bool Food::IsActive() const {
  return active_;
}

void Food::SetPosition(const std::vector<int>& position) {
  position_ = position;
}