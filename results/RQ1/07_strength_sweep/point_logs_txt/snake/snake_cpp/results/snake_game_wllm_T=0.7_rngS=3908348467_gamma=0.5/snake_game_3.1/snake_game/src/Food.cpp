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

Food::Food() : position_{-1, -1}, is_active_(false) {
  // Initialize food as inactive (not generated yet)
}

void Food::Generate(Position position) {
  position_ = position;
  is_active_ = true;
}

bool Food::Consume() {
  if (is_active_) {
    is_active_ = false;
    // Mark position as invalid after consumption
    position_ = {-1, -1};
    return true;
  }
  return false;
}

Position Food::GetPosition() const {
  return position_;
}

bool Food::IsActive() const {
  return is_active_;
}