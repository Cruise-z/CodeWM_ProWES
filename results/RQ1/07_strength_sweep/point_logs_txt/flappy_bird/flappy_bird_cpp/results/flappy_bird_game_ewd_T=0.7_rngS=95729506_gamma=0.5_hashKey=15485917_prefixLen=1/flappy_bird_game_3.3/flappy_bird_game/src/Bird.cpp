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

// Default constructor initializes bird at ground level with zero velocity
Bird::Bird() : y_position_(0.0f), y_velocity_(0.0f) {}

// Makes the bird flap its wings, applying upward velocity
void Bird::flap() {
  // Apply upward velocity when flapping
  y_velocity_ = -5.0f;  // Adjust this value to control flap strength
}

// Updates the bird's position due to gravity
void Bird::fall() {
  // Apply gravity to decrease velocity (making bird fall)
  y_velocity_ += 0.5f;  // Adjust this value to control gravity strength
  
  // Update position based on velocity
  y_position_ += y_velocity_;
}

// Gets the current y position of the bird
float Bird::get_y_position() const {
  return y_position_;
}

// Gets the current y velocity of the bird
float Bird::get_y_velocity() const {
  return y_velocity_;
}