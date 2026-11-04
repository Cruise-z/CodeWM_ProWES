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

#include "Bird.h"

/// @brief Default constructor initializes bird at starting position
Bird::Bird() : y_position_(300.0f), velocity_(0.0f) {}

/// @brief Makes the bird flap its wings, causing it to rise
void Bird::flap() {
  // Apply upward velocity when flapping
  velocity_ = -8.0f;
}

/// @brief Updates the bird's position due to gravity
void Bird::fall() {
  // Apply gravity to velocity
  velocity_ += 0.5f;
  
  // Update position based on velocity
  y_position_ += velocity_;
}

/// @brief Gets the current Y position of the bird
/// @return Current Y coordinate
float Bird::GetY() const {
  return y_position_;
}