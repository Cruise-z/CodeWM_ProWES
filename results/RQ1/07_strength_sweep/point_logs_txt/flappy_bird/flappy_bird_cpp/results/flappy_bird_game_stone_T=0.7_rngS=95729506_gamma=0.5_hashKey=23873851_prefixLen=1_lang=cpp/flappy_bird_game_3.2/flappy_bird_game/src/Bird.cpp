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

// Default constructor initializes bird position and velocity
Bird::Bird()
    : position_y_(300.0),  // Start at center of screen
      velocity_y_(0.0) {    // Initially not moving vertically

}

// Make the bird flap its wings, applying upward force
void Bird::flap() {
  // Reset vertical velocity to a positive value (upward motion)
  velocity_y_ = -8.0;  // Adjust this value to control flap strength
}

// Apply gravity to make the bird fall
void Bird::fall() {
  // Apply gravitational acceleration
  velocity_y_ += 0.5;  // Adjust this value to control gravity strength
  
  // Update position based on velocity
  position_y_ += velocity_y_;
}