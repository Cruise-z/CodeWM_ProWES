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
/// @brief Implementation of the Flappy Bird entity.

#include "Bird.h"

/// @brief Constructs a new Bird instance.
/// Initial position is set to 0 (ground level).
Bird::Bird() : position_(0) {}

/// @brief Makes the bird flap its wings.
/// This action causes the bird to move upward.
void Bird::flap() {
  // Flap increases the bird's position (moves upward)
  position_ += 20;
}

/// @brief Makes the bird fall due to gravity.
/// This action causes the bird to move downward.
void Bird::fall() {
  // Fall decreases the bird's position (moves downward)
  position_ -= 10;
}

/// @brief Gets the current position of the bird.
/// @return The y-coordinate of the bird's position.
int Bird::get_position() const {
  return position_;
}