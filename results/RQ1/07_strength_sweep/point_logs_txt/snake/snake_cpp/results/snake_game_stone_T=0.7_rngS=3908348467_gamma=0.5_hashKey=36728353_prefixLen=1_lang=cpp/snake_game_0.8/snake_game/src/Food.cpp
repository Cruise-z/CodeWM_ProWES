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

Food::Food() : position_({0, 0}) {}

void Food::generate(const std::pair<int, int>& position) {
    position_ = position;
}

void Food::consume() {
    // For simplicity, we'll just invalidate the food position
    // In a more complex implementation, this might trigger regeneration
    position_ = {-1, -1};  // Invalid position to indicate consumed
}

std::pair<int, int> Food::getPosition() const {
    return position_;
}

bool Food::isAvailable() const {
    // Food is available if it has a valid position
    return position_.first >= 0 && position_.second >= 0;
}