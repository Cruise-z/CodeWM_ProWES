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

Player::Player() {
  // Default constructor - initialize player with default values
}

void Player::place_mark(int position) {
  // Validate the position is within valid range [0, 8]
  if (position < 0 || position > 8) {
    throw std::invalid_argument("Position must be between 0 and 8 inclusive");
  }
  
  // In a more complete implementation, this would place a mark on the board
  // For now, we just validate the input and do nothing else
  // This is a placeholder for the actual placement logic
}