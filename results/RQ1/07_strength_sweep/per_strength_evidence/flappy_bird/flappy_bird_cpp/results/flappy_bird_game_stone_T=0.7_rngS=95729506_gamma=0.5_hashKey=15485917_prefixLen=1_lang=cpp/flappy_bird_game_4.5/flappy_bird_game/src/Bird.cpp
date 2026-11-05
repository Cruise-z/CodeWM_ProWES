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

// Constructor implementation
Bird::Bird() : position_(0.0), velocity_(0.0) {}

// Destructor implementation
Bird::~Bird() = default;

// Make the bird flap
void Bird::flap() {
  // Flapping adds upward velocity to the bird
  velocity_ = -5.0;  // Adjust this value to control flap strength
}

// Make the bird fall
void Bird::fall() {
  // Gravity pulls the bird down
  velocity_ += 0.5;  // Adjust this value to control gravity strength
  position_ += velocity_;  // Update position based on velocity
}