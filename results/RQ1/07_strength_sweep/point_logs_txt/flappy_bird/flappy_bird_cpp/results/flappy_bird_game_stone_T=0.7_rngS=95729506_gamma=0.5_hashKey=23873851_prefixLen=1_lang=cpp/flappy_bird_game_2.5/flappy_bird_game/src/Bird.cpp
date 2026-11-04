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

/// @brief Default constructor for Bird
/// Initializes bird at starting position with zero velocity
Bird::Bird() : y_position_(250.0), y_velocity_(0.0) {}

/// @brief Make the bird flap its wings (apply upward force)
/// Increases the vertical velocity to simulate upward motion
void Bird::flap() {
  // Apply upward force to bird's velocity
  y_velocity_ = -8.0;  // Adjust this value to control flap strength
}

/// @brief Apply gravity to make the bird fall
/// Decreases the vertical velocity to simulate gravitational pull
void Bird::fall() {
  // Apply downward acceleration due to gravity
  y_velocity_ += 0.5;  // Adjust this value to control gravity strength
  
  // Update position based on velocity
  y_position_ += y_velocity_;
}