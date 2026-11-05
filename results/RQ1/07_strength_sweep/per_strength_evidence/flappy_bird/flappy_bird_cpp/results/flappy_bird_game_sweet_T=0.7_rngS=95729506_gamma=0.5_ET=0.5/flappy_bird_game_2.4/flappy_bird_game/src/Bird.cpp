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

/// @file Bird.cpp
/// @brief Implementation of the Bird class that represents the bird entity in the game.

#include "Bird.h"

/// @brief Constructs a new Bird object with default position.
Bird::Bird() : position_(0) {}

/// @brief Makes the bird flap its wings, causing it to move upward.
void Bird::flap() {
  position_ += 1;  // Simplified flap movement
}

/// @brief Makes the bird fall due to gravity.
void Bird::fall() {
  position_ -= 1;  // Simplified fall movement
}

/// @brief Gets the current vertical position of the bird.
/// @return The vertical position as an integer.
int Bird::getPosition() const {
  return position_;
}