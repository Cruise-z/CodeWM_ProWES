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

// Constructor initializes bird's position and velocity
Bird::Bird() : position_(0.0), velocity_(0.0) {}

// Make the bird flap its wings, which increases upward velocity
void Bird::flap() {
  // Flap imparts a fixed upward velocity
  velocity_ = -8.0;
}

// Make the bird fall due to gravity, updating its position
void Bird::fall() {
  // Apply gravity to velocity
  velocity_ += 0.5;
  
  // Update position based on velocity
  position_ += velocity_;
}