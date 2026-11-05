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
#include <vector>

// Default constructor
Player::Player() = default;

// Default destructor
Player::~Player() = default;

// Place a mark at the specified position
// @param position The position where the mark should be placed
void Player::place_mark(int position) {
  // In a real implementation, this would likely store the position
  // or interact with a game board representation
  // For now, we'll just acknowledge the action
  (void)position;  // Suppress unused parameter warning
}