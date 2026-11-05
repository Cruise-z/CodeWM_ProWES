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
#include <stdexcept>

Food::Food()
    : rng_(std::random_device{}()),
      dist_x_(0, 19),   // Default range for x coordinate
      dist_y_(0, 19) {   // Default range for y coordinate
}

Position Food::Generate() {
  // Generate random position within the predefined ranges
  int x = dist_x_(rng_);
  int y = dist_y_(rng_);
  
  // Return the generated position
  return Position(x, y);
}

void Food::Consume() {
  // Currently does nothing, but can be extended for future functionality
  // For example, could reset food position or update score
}