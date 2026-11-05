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

Food::Food() : position_(), is_available_(false) {
  // Initialize food to an invalid position and mark as unavailable
}

void Food::Generate(Position position) {
  // Set the food position and mark it as available
  position_ = position;
  is_available_ = true;
}

bool Food::Consume() {
  // If food is available, consume it and mark as unavailable
  if (is_available_) {
    is_available_ = false;
    return true;
  }
  // If no food is available, return false
  return false;
}

Position Food::GetPosition() const {
  // Return the current position of the food
  return position_;
}

bool Food::IsAvailable() const {
  // Return whether food is currently available
  return is_available_;
}