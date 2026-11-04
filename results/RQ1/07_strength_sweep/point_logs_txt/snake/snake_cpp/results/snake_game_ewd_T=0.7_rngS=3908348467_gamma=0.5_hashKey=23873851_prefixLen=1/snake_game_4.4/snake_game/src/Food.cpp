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

namespace snake_game {

Food::Food() : is_available_(false) {
  // Food is initially not available
  // It will be generated when needed
}

void Food::Generate() {
  // In a real implementation, this would generate a random position
  // For now, we'll set a fixed position for testing purposes
  // In a full implementation, you'd want to ensure the position is valid
  // (not on top of the snake)
  position_ = {5, 5};
  is_available_ = true;
}

void Food::Consume() {
  // Mark food as consumed
  is_available_ = false;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}

bool Food::IsAvailable() const {
  return is_available_;
}

}  // namespace snake_game