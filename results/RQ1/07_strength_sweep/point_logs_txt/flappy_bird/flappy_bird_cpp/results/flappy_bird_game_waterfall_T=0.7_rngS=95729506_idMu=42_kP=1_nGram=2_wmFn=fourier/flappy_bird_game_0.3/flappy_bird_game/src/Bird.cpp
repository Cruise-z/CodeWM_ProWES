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

// Default constructor initializes bird properties
Bird::Bird()
    : y_position_(300.0),  // Starting y position
      y_velocity_(0.0) {   // Initial velocity is zero
}

// Make the bird flap its wings, which adds upward velocity
void Bird::flap() {
  // Flap adds upward velocity to the bird
  y_velocity_ = -8.0;  // Adjust this value to control flap strength
}

// Make the bird fall due to gravity
void Bird::fall() {
  // Apply gravity by increasing downward velocity
  y_velocity_ += 0.5;  // Adjust this value to control gravity strength
  
  // Update position based on velocity
  y_position_ += y_velocity_;
}