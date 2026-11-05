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

// Default constructor
Player::Player() = default;

// Default destructor
Player::~Player() = default;

// Places a mark at the specified position
// Args:
//   position: The position where the mark should be placed (0-8)
void Player::place_mark(int position) {
  // In a more complex implementation, this might involve
  // validating the position and placing a mark on the board
  // For now, we just accept the position parameter
  (void)position;  // Suppress unused parameter warning
}