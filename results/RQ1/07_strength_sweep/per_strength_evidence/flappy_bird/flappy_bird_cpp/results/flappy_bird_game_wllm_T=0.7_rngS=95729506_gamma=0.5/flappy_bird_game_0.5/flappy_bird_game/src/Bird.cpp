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
/// @brief Implementation file for the Bird class that represents the bird entity in the game.

#include "Bird.h"

/// @brief Constructs a new Bird object.
/// Initializes the bird with default values.
Bird::Bird()
    : is_flapping_(false),
      velocity_(0.0) {}

/// @brief Makes the bird flap its wings.
/// Sets the flapping state to true and applies an upward velocity.
void Bird::flap() {
  is_flapping_ = true;
  velocity_ = -8.0;  // Upward velocity when flapping
}

/// @brief Lets the bird fall due to gravity.
/// Applies downward acceleration to simulate gravity.
void Bird::fall() {
  is_flapping_ = false;
  velocity_ += 0.5;  // Gravity effect
}