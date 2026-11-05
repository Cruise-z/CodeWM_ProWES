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

#include "Player.h"
#include <stdexcept>

// Default constructor
Player::Player() {
  // Initialize any necessary state
}

// Default destructor
Player::~Player() {
  // Cleanup if necessary
}

// Place a mark at the specified position
// Parameter: position - the position where the mark should be placed (0-8)
void Player::place_mark(int position) {
  // Validate position range
  if (position < 0 || position > 8) {
    throw std::out_of_range("Position must be between 0 and 8");
  }
  
  // In a real implementation, this would store the position
  // For now, we just validate the input
}