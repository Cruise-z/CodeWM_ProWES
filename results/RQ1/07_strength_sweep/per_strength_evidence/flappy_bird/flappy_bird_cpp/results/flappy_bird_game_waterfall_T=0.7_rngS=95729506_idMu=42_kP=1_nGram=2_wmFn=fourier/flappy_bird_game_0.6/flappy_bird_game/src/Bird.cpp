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

// Default constructor initializes the bird at a starting position
Bird::Bird() : y_position_(250.0), y_velocity_(0.0) {}

// Make the bird flap its wings, which causes it to jump upward
void Bird::flap() {
  // Apply an upward force to the bird's velocity
  y_velocity_ = -8.0;  // Adjust this value to control jump height
}

// Let the bird fall due to gravity
void Bird::fall() {
  // Apply gravity to increase the downward velocity
  y_velocity_ += 0.5;  // Adjust this value to control falling speed
  
  // Update the bird's position based on its velocity
  y_position_ += y_velocity_;
}