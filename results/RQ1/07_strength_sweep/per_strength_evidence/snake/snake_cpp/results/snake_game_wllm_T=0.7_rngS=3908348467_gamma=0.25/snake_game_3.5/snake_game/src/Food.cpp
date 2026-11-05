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
#include <cstdlib>
#include <ctime>

Food::Food() : position_(0, 0), is_available_(false) {
  // Seed the random number generator
  std::srand(static_cast<unsigned int>(std::time(nullptr)));
}

void Food::Generate(Position position) {
  position_ = position;
  is_available_ = true;
}

bool Food::Consume() {
  if (is_available_) {
    is_available_ = false;
    return true;
  }
  return false;
}

Position Food::GetPosition() const {
  return position_;
}

bool Food::IsAvailable() const {
  return is_available_;
}