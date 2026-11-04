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
/// @details Initializes the bird's position to 0.
Bird::Bird() : position_(0) {}

/// @brief Makes the bird flap its wings, causing it to move upward.
/// @details Increases the bird's vertical position by 10 units.
void Bird::flap() {
  position_ += 10;
}

/// @brief Causes the bird to fall due to gravity.
/// @details Decreases the bird's vertical position by 5 units.
void Bird::fall() {
  position_ -= 5;
}

/// @brief Gets the current vertical position of the bird.
/// @return The y-coordinate of the bird's position.
int Bird::getPosition() const {
  return position_;
}