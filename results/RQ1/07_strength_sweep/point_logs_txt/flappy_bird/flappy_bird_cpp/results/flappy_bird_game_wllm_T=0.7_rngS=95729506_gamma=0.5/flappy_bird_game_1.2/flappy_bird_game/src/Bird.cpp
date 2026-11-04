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
/// Initializes the bird's position and velocity.
Bird::Bird() : velocity_(0.0), position_(300.0) {}

/// @brief Makes the bird flap its wings, initiating upward movement.
/// Applies an upward force to the bird's velocity.
void Bird::flap() {
    // Apply upward velocity when flapping
    velocity_ = -8.0;  // Adjust this value to change flap strength
}

/// @brief Causes the bird to fall due to gravity.
/// Updates the bird's position based on its velocity.
void Bird::fall() {
    // Apply gravity effect
    velocity_ += 0.5;  // Adjust this value to change gravity strength
    position_ += velocity_;  // Update position based on velocity
}