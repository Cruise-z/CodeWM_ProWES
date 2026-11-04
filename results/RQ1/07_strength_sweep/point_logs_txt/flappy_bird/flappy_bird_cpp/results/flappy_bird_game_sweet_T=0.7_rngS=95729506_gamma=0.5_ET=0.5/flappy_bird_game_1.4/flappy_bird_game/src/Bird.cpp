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
Bird::Bird() : y_position_(250.0), y_velocity_(0.0) {}

/// @brief Makes the bird flap its wings.
/// This increases the bird's upward velocity to simulate flapping.
void Bird::flap() {
  // Apply upward force to the bird
  y_velocity_ = -8.0;
}

/// @brief Makes the bird fall due to gravity.
/// This updates the bird's position based on its velocity and gravity.
void Bird::fall() {
  // Apply gravity to the bird's velocity
  y_velocity_ += 0.5;
  
  // Update the bird's position based on its velocity
  y_position_ += y_velocity_;
}