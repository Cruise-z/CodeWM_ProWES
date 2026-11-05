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

/**
 * @brief Constructs a new Bird object with default position and velocity.
 */
Bird::Bird() : position_(0.0), velocity_(0.0) {}

/**
 * @brief Makes the bird flap its wings, causing it to rise.
 * This increases the bird's velocity upward.
 */
void Bird::flap() {
  // Flapping causes an upward velocity change
  velocity_ = -5.0;  // Adjust this value to control flap strength
}

/**
 * @brief Makes the bird fall due to gravity.
 * This updates the bird's position based on its velocity.
 */
void Bird::fall() {
  // Apply gravity to the velocity
  velocity_ += 0.5;  // Adjust this value to control gravity strength
  
  // Update position based on velocity
  position_ += velocity_;
}