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
 * 
 * This method increases the bird's velocity in the upward direction,
 * simulating the effect of flapping wings.
 */
void Bird::flap() {
  // Flap increases the velocity upward (negative y-direction)
  velocity_ = -5.0;  // Adjust this value to control flap strength
}

/**
 * @brief Makes the bird fall due to gravity.
 * 
 * This method updates the bird's position based on its current velocity
 * and applies gravity to accelerate the fall.
 */
void Bird::fall() {
  // Apply gravity to increase velocity downward
  velocity_ += 0.5;  // Adjust this value to control gravity strength
  
  // Update position based on velocity
  position_ += velocity_;
}